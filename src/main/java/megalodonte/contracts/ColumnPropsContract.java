package megalodonte.contracts;

/**
 * Shared column alignment and sizing operations.
 *
 * <p>A column stacks its children vertically. By default it wraps its content in both
 * directions, aligns children to the top-start and has a transparent background. Children
 * that fill the height share the space left by their siblings.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface ColumnPropsContract<P> extends LayoutPropsContract<P> {
    /**
     * Sets the background color.
     *
     * @param color CSS-like color, or {@code null} for a transparent column
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Makes the column as wide as its parent.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Makes the column as tall as its parent; inside another column it takes the vertical
     * space left by its siblings.
     *
     * @return these props, for chaining
     */
    P fillHeight();

    /**
     * Centers the children horizontally (default: start).
     *
     * @return these props, for chaining
     */
    P centerHorizontally();

    /**
     * Centers the children vertically (default: top); visible only when the column is taller
     * than its content.
     *
     * @return these props, for chaining
     */
    P centerVertically();
}
