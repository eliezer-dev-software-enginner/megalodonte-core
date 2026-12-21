package megalodonte.contracts;

/**
 * Shared wrapping row layout and appearance.
 *
 * <p>Children are placed left to right and start a new line when the next child would pass
 * the available width. {@link LayoutPropsContract#spacingOf(int) spacingOf} is the
 * horizontal gap and, unless {@link #verticalSpacing(double)} is set, also the gap between
 * lines.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface FlowRowPropsContract<P> extends LayoutPropsContract<P> {
    /**
     * Sets the background color; without it Android paints the theme {@code background} color.
     *
     * @param color CSS-like color, or {@code null} for the platform default
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the gap between wrapped lines, independent of the horizontal spacing. Fractional
     * values are kept until the platform converts them to pixels (1.5dp at density 2 gives 3px).
     *
     * @param units gap in dp (Android) or scaled logical units (desktop); zero or more
     * @return these props, for chaining
     */
    P verticalSpacing(double units);

    /**
     * Makes the flow as wide as its parent, which also sets where lines wrap.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Centers each line horizontally instead of aligning it to the start.
     *
     * @return these props, for chaining
     */
    P centerHorizontally();
}
