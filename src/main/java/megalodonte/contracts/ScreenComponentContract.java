package megalodonte.contracts;

/**
 * Screen composition and lifecycle without native toolkit types.
 *
 * @param <C> the platform component type returned by {@link #render()}
 */
public interface ScreenComponentContract<C> extends ScreenLifecycle {
    /**
     * Builds the screen's component tree. The router calls it when the screen is mounted
     * (and the desktop live reload may call it again), so keep long-lived data in fields or
     * states rather than rebuilding it here; state subscriptions made during the call are
     * released when that render is discarded.
     *
     * @return the root component of the screen
     */
    C render();
}
