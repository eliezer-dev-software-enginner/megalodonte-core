package megalodonte.contracts;

/**
 * Lifecycle callbacks the router calls on a routed screen, on the UI thread. Both default
 * to doing nothing.
 */
public interface ScreenLifecycle {
    /**
     * Called once after the screen instance was created and rendered, when it becomes the
     * active screen of its window. Start timers, loads or subscriptions here.
     */
    default void onMount() { }

    /**
     * Called once when the screen is discarded: replaced by navigation, its window closed,
     * or (on Android) removed from the back stack. Release resources started in
     * {@link #onMount()}; the instance is not shown again afterwards.
     */
    default void onDestroy() { }
}
