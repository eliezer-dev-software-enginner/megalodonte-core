package megalodonte.contracts;

/**
 * Platform-neutral contract for a wrapper that makes any component clickable:
 * {@code new Clickable(content).onClick(() -> ...)}.
 *
 * @param <C> the platform component type wrapped by the clickable
 * @param <S> the implementing clickable type, returned by fluent setters
 */
public interface ClickableContract<C, S extends ClickableContract<C, S>> {
    /** The single component that receives the click. */
    C content();

    /** Fluent — chain after the constructor. Replaces any previous callback. */
    S onClick(Runnable onClick);

    void setOnClick(Runnable onClick);

    Runnable getOnClick();

    /** Disabled clickables ignore activation from pointer, touch and keyboard. */
    void setEnabled(boolean enabled);

    boolean isEnabled();

    /** Runs the callback when enabled; platforms call this on every activation. */
    default void performClick() {
        Runnable action = getOnClick();
        if (isEnabled() && action != null) action.run();
    }
}
