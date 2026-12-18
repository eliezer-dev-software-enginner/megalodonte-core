package megalodonte.contracts;

/**
 * Platform-neutral contract for a wrapper that makes any component clickable:
 * {@code new Clickable(content).onClick(() -> ...)}.
 *
 * <p>The platform wrapper turns pointer, touch and keyboard activation (Enter or Space on
 * desktop, after a primary-button press released inside the component) into
 * {@link #performClick()}, so the callback runs on the UI thread (the JavaFX Application
 * Thread on desktop, the main thread on Android).
 *
 * @param <C> the platform component type wrapped by the clickable
 * @param <S> the implementing clickable type, returned by fluent setters
 */
public interface ClickableContract<C, S extends ClickableContract<C, S>> {
    /**
     * The single component that receives the click.
     *
     * @return the wrapped component
     */
    C content();

    /**
     * Fluent — chain after the constructor. Replaces any previous callback.
     *
     * @param onClick action to run on activation, or {@code null} to make clicks do nothing
     * @return this clickable, for chaining
     */
    S onClick(Runnable onClick);

    /**
     * Non-fluent form of {@link #onClick(Runnable)}, for callers that change the action later.
     *
     * @param onClick action to run on activation, or {@code null} for none
     */
    void setOnClick(Runnable onClick);

    /**
     * Returns the current callback.
     *
     * @return the action run on activation, or {@code null} when none is set
     */
    Runnable getOnClick();

    /**
     * Disabled clickables ignore activation from pointer, touch and keyboard.
     * Implementations may also update the visual or accessibility state.
     *
     * @param enabled {@code false} to ignore activations
     */
    void setEnabled(boolean enabled);

    /**
     * Tells whether activations currently run the callback.
     *
     * @return {@code true} when enabled
     */
    boolean isEnabled();

    /**
     * Runs the callback when enabled; platforms call this on every activation. Calling it
     * directly simulates a click; it does nothing while disabled or without a callback.
     * Exceptions thrown by the callback propagate to the caller.
     */
    default void performClick() {
        Runnable action = getOnClick();
        if (isEnabled() && action != null) action.run();
    }
}
