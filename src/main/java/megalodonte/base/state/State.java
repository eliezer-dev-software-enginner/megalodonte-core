package megalodonte.base.state;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Observable mutable state container. Holds a value and notifies subscribers
 * on change (skip-set semantics: equal values are not propagated).
 * <p>
 * Subscribers are called immediately upon subscription with the current value.
 * <p>
 * Notification is synchronous, on the thread that calls {@link #set}. The value is
 * {@code volatile}, so {@link #get()} sees the latest write from any thread, but the
 * listener list is not synchronized: subscribe, unsubscribe and set from the UI thread
 * (the JavaFX Application Thread on desktop) when the listeners touch UI nodes.
 *
 * @param <T> the type of the held value
 */
public class State<T> implements ReadableState<T> {

    private volatile T value;
    private final List<Consumer<T>> listeners = new ArrayList<>();

    /**
     * Creates a new state with the given initial value. No listener exists yet,
     * so nothing is notified.
     *
     * @param initial the starting value, possibly {@code null}
     */
    public State(T initial) {
        this.value = initial;
    }

    /**
     * Factory method for creating a new state; reads better in fluent code than the constructor.
     *
     * @param initial the starting value, possibly {@code null}
     * @param <T>     the type of the held value
     * @return a new state holding {@code initial}
     */
    public static <T> State<T> of(T initial) {
        return new State<>(initial);
    }

    /**
     * Returns the current value without subscribing.
     *
     * @return the current value, possibly {@code null}
     */
    public T get() {
        return value;
    }

    /**
     * Returns the current value, or {@code defaultValue} if null. The state itself is not changed.
     *
     * @param defaultValue value to return while the state holds {@code null}
     * @return the current value when non-null, otherwise {@code defaultValue}
     */
    public T getOrDefault(T defaultValue) {
        return value == null? defaultValue : value;
    }


    /**
     * Tells whether the state currently holds {@code null}.
     *
     * @return {@code true} if the current value is null
     */
    @Override
    public boolean isNull() {
        return get() == null;
    }

    /**
     * Sets the value and notifies subscribers if the value changed.
     * Uses {@link Objects#equals} for comparison.
     * <p>
     * Listeners are called in subscription order over a snapshot, so a listener may
     * unsubscribe itself (or subscribe others) during the notification. Mutating a list or
     * object held by the state and setting the same instance again does not notify, because
     * it is equal to itself; set a new instance instead.
     *
     * @param newValue the new value
     */
    public void set(T newValue) {
        if (Objects.equals(this.value, newValue)) {
            return;
        }

        this.value = newValue;

        for (var listener : List.copyOf(listeners)) {
            listener.accept(newValue);
        }
    }

    /**
     * Subscribes a listener to value changes. Called immediately with the
     * current value, then again on every subsequent {@link #set} that
     * produces a different value.
     * <p>
     * When called while a {@link SubscriptionScope#capture} render is active, the listener
     * is removed when that scope closes (for example when the screen re-renders or is
     * destroyed); outside a capture it stays until {@link #unsubscribe(Consumer)}. If the
     * immediate call throws, the listener is removed and the exception propagates.
     *
     * @param listener called with each new value
     */
    public void subscribe(Consumer<T> listener) {
        listeners.add(listener);
        SubscriptionScope.onClose(() -> unsubscribe(listener));
        try { listener.accept(value); }
        catch (RuntimeException error) { listeners.remove(listener); throw error; }
    }

    /**
     * Removes one registration of {@code listener}.
     *
     * @param listener the exact listener instance that was subscribed
     * @return {@code true} if it was registered and has been removed
     */
    @Override public boolean unsubscribe(Consumer<T> listener) { return listeners.remove(listener); }
}
