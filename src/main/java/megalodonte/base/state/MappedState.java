package megalodonte.base.state;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Lazy mapping: a derived value only observes its source while it has subscribers.
 *
 * <p>Created by {@link ReadableState#map(Function)}. The mapped value is not cached:
 * {@link #get()} applies the mapper to the current source value on every call. Each
 * subscription owns its own source subscription, so closing the last one leaves no
 * listener on the source and the derived state can be garbage collected with it.
 *
 * <p>Not thread-safe: subscribe and unsubscribe on the thread that drives the source
 * (the UI thread in practice).
 *
 * @param <T> the source value type
 * @param <R> the mapped value type
 */
final class MappedState<T, R> implements ReadableState<R> {
    private final ReadableState<T> source;
    private final Function<T, R> mapper;
    // Keyed by identity: the same lambda instance may be subscribed more than once,
    // and each subscription keeps its own handle.
    private final Map<Consumer<R>, List<Subscription>> registrations = new IdentityHashMap<>();

    /**
     * Creates the derived view; nothing is subscribed until a listener arrives.
     *
     * @param source the state to derive from
     * @param mapper pure function applied to each source value; must not be null
     * @throws NullPointerException if {@code mapper} is null
     */
    MappedState(ReadableState<T> source, Function<T, R> mapper) {
        this.source = source; this.mapper = Objects.requireNonNull(mapper);
    }

    /**
     * Applies the mapper to the current source value; it is recomputed on every call.
     *
     * @return the mapped value
     */
    @Override public R get() { return mapper.apply(source.get()); }

    /**
     * Tells whether the mapped value is null; this evaluates the mapper once.
     *
     * @return {@code true} when the mapper yields {@code null} for the current source value
     */
    @Override public boolean isNull() { return get() == null; }

    /**
     * Same as {@link #observe(Consumer)} without returning the handle; remove the listener
     * with {@link #unsubscribe(Consumer)} or let the active {@link SubscriptionScope} do it.
     *
     * @param listener called with the current mapped value and with every distinct change
     * @throws NullPointerException if {@code listener} is null
     */
    @Override public void subscribe(Consumer<R> listener) { observe(listener); }

    /**
     * Subscribes to the source and forwards mapped values to {@code listener}. The listener
     * is called immediately with the current mapped value, then only when a new source value
     * maps to a different result ({@link Objects#equals}); for example mapping a count to
     * {@code count > 0} notifies only when the sign flips. When called during a
     * {@link SubscriptionScope#capture} render, the subscription is closed with that scope.
     *
     * @param listener receives the mapped values; must not be null
     * @return a handle that removes this subscription and its source subscription; closing it twice is harmless
     * @throws NullPointerException if {@code listener} is null
     */
    @Override public Subscription observe(Consumer<R> listener) {
        Objects.requireNonNull(listener);
        Consumer<T> mapped = new Consumer<>() {
            // Per-subscription memory of the last delivered value, so equal results are skipped.
            boolean initialized;
            R previous;

            /**
             * Maps a source value and forwards it when it is the first value or differs from
             * the last one delivered to this listener.
             *
             * @param value the new source value
             */
            @Override public void accept(T value) {
                R next = mapper.apply(value);
                if (!initialized || !Objects.equals(previous, next)) {
                    initialized = true; previous = next; listener.accept(next);
                }
            }
        };
        Subscription parent = source.observe(mapped);
        List<Subscription> handles = registrations.computeIfAbsent(listener, ignored -> new ArrayList<>());
        // One-element array: the cleanup lambda must reference its own Subscription.
        Subscription[] holder = new Subscription[1];
        holder[0] = Subscription.once(() -> {
            parent.close(); handles.remove(holder[0]);
            if (handles.isEmpty()) registrations.remove(listener);
        });
        handles.add(holder[0]);
        SubscriptionScope.onClose(holder[0]::close);
        return holder[0];
    }

    /**
     * Removes one subscription of {@code listener} (the oldest one when it was subscribed
     * several times) and its source subscription.
     *
     * @param listener the exact listener instance passed to subscribe/observe
     * @return {@code true} if a subscription was removed, {@code false} if none was active
     */
    @Override public boolean unsubscribe(Consumer<R> listener) {
        List<Subscription> handles = registrations.get(listener);
        if (handles == null || handles.isEmpty()) return false;
        handles.get(0).close();
        return true;
    }
}
