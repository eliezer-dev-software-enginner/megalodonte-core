package megalodonte.contracts;

/**
 * Shared fixed-cell wrapping grid layout.
 *
 * <p>Every child is laid out in a cell of the same tile size, and the number of columns
 * follows the available width: {@code max(1, (width + hGap) / (tileWidth + hGap))}. For
 * example, 360 units of width with 100-unit tiles and an 8-unit gap give
 * {@code (360 + 8) / 108 = 3} columns. Lengths are in dp on Android and in logical units on
 * desktop, multiplied there by the {@link megalodonte.base.scale.ScaleProvider} factor into
 * pixels.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface GridFlowPropsContract<P> {
    /**
     * Sets the cell size every child is given. Android forces children to exactly this size
     * and uses 120 x 80 when it is never called.
     *
     * @param width  tile width; must be positive
     * @param height tile height; must be positive
     * @return these props, for chaining
     */
    P tileSize(double width, double height);

    /**
     * Sets the minimum width of the grid, which also serves as its width when the parent
     * imposes no width limit.
     *
     * @param width minimum width; must be positive
     * @return these props, for chaining
     */
    P minWidth(double width);

    /**
     * Uses the same gap between rows and between columns.
     *
     * @param units gap; zero or more
     * @return these props, for chaining
     */
    P spacingOf(int units);

    /**
     * Sets the gap between rows.
     *
     * @param units gap; zero or more
     * @return these props, for chaining
     */
    P spacingVertical(int units);

    /**
     * Sets the gap between columns; it also enters the column count formula.
     *
     * @param units gap; zero or more
     * @return these props, for chaining
     */
    P spacingHorizontal(int units);

    /**
     * Centers the block of columns in the available width instead of aligning it to the start.
     *
     * @return these props, for chaining
     */
    P centerHorizontally();
}
