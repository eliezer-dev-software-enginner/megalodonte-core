package megalodonte.base.state;

/**
 * Read-only view of an observable state container. Provides read access
 * and subscription without write capability.
 *
 * <p>Components accept this type for reactive props (colors, font sizes, conditions),
 * so callers can pass a writable {@link State}, a derived {@link #map(java.util.function.Function)}
 * view or a platform computed state. Listeners run synchronously on the thread that
 * changes the value; UI code should change state on the UI thread (the JavaFX
 * Application Thread on desktop, the main thread on Android).
 *
 * @param <T> the type of the held value
 */
public interface ReadableState<T> {
    /**
     * Returns the current value without subscribing.
     *
     * @return the current value, possibly {@code null}
     */
    T get();

    /**
     * Tells whether the current value is null.
     *
     * @return {@code true} if the current value is null
     */
    boolean isNull();

    /**
     * Subscribes a listener to value changes. Called immediately with the current value.
     * Implementations register the removal with the active {@link SubscriptionScope}, so a
     * subscription made while a screen renders ends when that render is discarded.
     *
     * @param listener called with the current value and then with each change
     */
    void subscribe(java.util.function.Consumer<T> listener);

    /**
     * Removes a listener added with {@link #subscribe(java.util.function.Consumer)}.
     * The default refuses, for implementations that cannot dispose of listeners.
     *
     * @param listener the exact listener instance that was subscribed
     * @return {@code true} if the listener was registered and has been removed
     * @throws UnsupportedOperationException in this default implementation
     */
    default boolean unsubscribe(java.util.function.Consumer<T> listener) {
        throw new UnsupportedOperationException("This state implementation does not support disposable subscriptions");
    }

    /**
     * Subscribes like {@link #subscribe(java.util.function.Consumer)} and returns a handle
     * that removes the listener. The listener is called immediately with the current value.
     *
     * @param listener called with the current value and then with each change
     * @return a handle whose first {@code close()} unsubscribes; later calls do nothing.
     *         With the default {@link #unsubscribe} the close throws
     *         {@link UnsupportedOperationException}
     */
    default Subscription observe(java.util.function.Consumer<T> listener) {
        subscribe(listener);
        return Subscription.once(() -> unsubscribe(listener));
    }

    /**
     * Creates a derived state by applying a mapping function. The derived state
     * updates automatically whenever this state changes.
     *
     * <p>The derived state is lazy: it observes this state only while it has listeners, does
     * not cache the mapped value ({@code get()} re-applies the mapper), and notifies a listener
     * only when the mapped result differs from the previous one it received.
     *
     * @param mapper the transformation to apply; must not be null
     * @param <R>    the type of the derived state
     * @return a new read-only state that tracks this state through the mapper
     * @throws NullPointerException if {@code mapper} is null
     */
    default <R> ReadableState<R> map(java.util.function.Function<T, R> mapper) {
        return new MappedState<>(this, mapper);
    }
}
