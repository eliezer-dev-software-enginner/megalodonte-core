package megalodonte.contracts;

/**
 * Shared row alignment and sizing operations.
 *
 * <p>A row places its children side by side. Children that fill the width share the space
 * left by their siblings. On Android a row fills its parent's width by default; call
 * {@link #hugWidth()} to make it wrap its content.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface RowPropsContract<P> extends LayoutPropsContract<P> {
    /**
     * Sets the background color.
     *
     * @param color CSS-like color, or {@code null} for a transparent row
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Makes the row as wide as its parent.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Makes the row as tall as its parent.
     *
     * @return these props, for chaining
     */
    P fillHeight();

    /**
     * Makes the row only as wide as its content, undoing {@link #fillWidth()} or a fixed width.
     *
     * @return these props, for chaining
     */
    P hugWidth();

    /**
     * Centers the children horizontally; visible only when the row is wider than its content.
     *
     * @return these props, for chaining
     */
    P centerHorizontally();

    /**
     * Centers the children vertically; visible when the row is taller than its shortest child.
     *
     * @return these props, for chaining
     */
    P centerVertically();
}
