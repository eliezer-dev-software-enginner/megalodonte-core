package megalodonte.base.state;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Owns subscriptions created synchronously during a render, without owning its State.
 *
 * <p>The host wraps each screen render in {@link #capture(Supplier)}; every subscription
 * made by state implementations during that call registers its removal here through
 * {@link #onClose(Runnable)}. Closing the scope when the render is replaced or the screen
 * is destroyed releases those listeners, so long-lived states do not keep old component
 * trees alive. The active scope is tracked per thread, so work done later (callbacks,
 * other threads) is not captured.
 */
public final class SubscriptionScope implements AutoCloseable {
    // Scope of the capture running on this thread; null outside any capture.
    private static final ThreadLocal<SubscriptionScope> CURRENT = new ThreadLocal<>();
    private final List<Runnable> cleanups = new ArrayList<>();
    private boolean closed;

    /**
     * Value built by the capture and the lifetime of its subscriptions.
     *
     * @param value the result returned by the builder, typically the rendered component tree
     * @param scope the scope to close when {@code value} is discarded
     * @param <T>   the type of the built value
     */
    public record Captured<T>(T value, SubscriptionScope scope) {}

    /** Created only by {@link #capture(Supplier)}, so every scope has an owner. */
    private SubscriptionScope() {}

    /**
     * Capture only work performed synchronously by builder, restoring any outer scope.
     * Nested captures are independent: subscriptions made inside the inner builder belong
     * only to the inner scope. If the builder fails, the partial scope is closed before the
     * failure propagates, so no listener leaks from a half-built render.
     *
     * @param builder code that builds the value and subscribes to states
     * @param <T>     the type of the built value
     * @return the built value together with the scope that owns its subscriptions
     * @throws RuntimeException any exception thrown by {@code builder}, with cleanup
     *                          failures added as suppressed exceptions
     */
    public static <T> Captured<T> capture(Supplier<T> builder) {
        SubscriptionScope previous = CURRENT.get();
        SubscriptionScope scope = new SubscriptionScope();
        CURRENT.set(scope);
        try {
            return new Captured<>(builder.get(), scope);
        } catch (RuntimeException | Error failure) {
            try { scope.close(); } catch (RuntimeException cleanupFailure) { failure.addSuppressed(cleanupFailure); }
            throw failure;
        } finally {
            if (previous == null) CURRENT.remove(); else CURRENT.set(previous);
        }
    }

    /**
     * Register cleanup if a render capture is active; otherwise leave ownership unchanged.
     * Outside a capture the call is a no-op and the caller remains responsible for removal.
     *
     * @param cleanup action that removes a subscription
     */
    public static void onClose(Runnable cleanup) {
        SubscriptionScope scope = CURRENT.get();
        if (scope != null) scope.cleanups.add(cleanup);
    }

    /**
     * Release this render's subscriptions once. Does not reset observable state values.
     * Cleanups run in reverse registration order (last subscribed, first released). Every
     * cleanup runs even if an earlier one throws; the first failure is rethrown afterwards
     * with the others suppressed. Further calls do nothing.
     *
     * @throws RuntimeException the first exception thrown by a cleanup
     */
    @Override public void close() {
        if (closed) return;
        closed = true;
        RuntimeException failure = null;
        for (int i = cleanups.size() - 1; i >= 0; i--) {
            try { cleanups.get(i).run(); }
            catch (RuntimeException error) {
                if (failure == null) failure = error; else failure.addSuppressed(error);
            }
        }
        cleanups.clear();
        if (failure != null) throw failure;
    }
}
