package megalodonte.base.state;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Handle that ends a state subscription. Returned by {@link ReadableState#observe}; it is
 * {@link AutoCloseable} so it can be used in try-with-resources or collected by a
 * {@link SubscriptionScope}.
 */
@FunctionalInterface
public interface Subscription extends AutoCloseable {
    /**
     * Ends the subscription. Narrows {@link AutoCloseable#close()} so callers need not
     * handle a checked exception.
     */
    @Override void close();

    /**
     * Wraps a cleanup so it runs at most once, even if the handle is closed several times
     * or from several owners (for example both a scope and the caller). The guard is atomic,
     * so concurrent closes also run it once.
     *
     * @param cleanup the action that removes the listener
     * @return an idempotent subscription handle
     */
    static Subscription once(Runnable cleanup) {
        AtomicBoolean closed = new AtomicBoolean();
        return () -> { if (closed.compareAndSet(false, true)) cleanup.run(); };
    }
}
