package megalodonte.contracts;

/**
 * Shared native table sizing and color roles.
 *
 * <p>Every color is optional: {@code null} falls back to the theme role named in each setter.
 * Lengths are in dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface SimpleTablePropsContract<P> {
    /**
     * Caps the width of the table; wider content scrolls horizontally.
     *
     * @param width maximum width; must be positive
     * @return these props, for chaining
     */
    P maxWidth(double width);
    /**
     * Caps the height of the table; taller content scrolls vertically.
     *
     * @param height maximum height; must be positive
     * @return these props, for chaining
     */
    P maxHeight(double height);
    /**
     * Sets the color behind the rows (visible around rounded corners and below the last row).
     *
     * @param color CSS-like color, or {@code null} for the theme {@code background} color
     * @return these props, for chaining
     */
    P bgColor(String color);
    /**
     * Sets the header row background.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code surface} color
     * @return these props, for chaining
     */
    P headerBgColor(String color);
    /**
     * Sets the header text color.
     *
     * @param color CSS-like color, or {@code null} for the theme secondary text color
     * @return these props, for chaining
     */
    P headerTextColor(String color);
    /**
     * Sets the outline color. On Android the color alone does not draw the outline: it also
     * needs a positive {@link #borderWidth(int)}.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code border} color
     * @return these props, for chaining
     */
    P borderColor(String color);
    /**
     * Sets the outline width; a positive value turns the outline on.
     *
     * @param width outline width; zero or more
     * @return these props, for chaining
     */
    P borderWidth(int width);
    /**
     * Sets the corner radius of the table; 0 uses the theme {@code radiusMd}.
     *
     * @param radius corner radius; zero or more
     * @return these props, for chaining
     */
    P borderRadius(int radius);
    /**
     * Turns alternating row colors on (the default) or off. When off, every row uses the
     * even-row color.
     *
     * @param striped {@code false} to paint all rows alike
     * @return these props, for chaining
     */
    P striped(boolean striped);
    /**
     * Sets the color of even rows (0-based index: the 1st, 3rd, ... data rows), and of every
     * row when not striped.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code surface} color
     * @return these props, for chaining
     */
    P rowEvenColor(String color);
    /**
     * Sets the color of odd rows (0-based index: the 2nd, 4th, ... data rows) when striped.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code background} color
     * @return these props, for chaining
     */
    P rowOddColor(String color);
    /**
     * Sets the row highlight under the mouse on desktop, or the touch feedback (ripple) color
     * on Android.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code hover} color
     * @return these props, for chaining
     */
    P rowHoverColor(String color);
    /**
     * Sets the background of the selected row; it wins over the stripe colors.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code selection} color
     * @return these props, for chaining
     */
    P selectionColor(String color);
    /**
     * Sets the highlight of the row that has keyboard focus.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code focusRing} color
     * @return these props, for chaining
     */
    P focusColor(String color);
    /**
     * Sets the text color of data cells.
     *
     * @param color CSS-like color, or {@code null} for the theme primary text color
     * @return these props, for chaining
     */
    P rowTextColor(String color);
    /**
     * Sets the color of the line drawn between rows.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code border} color
     * @return these props, for chaining
     */
    P separatorColor(String color);
    /**
     * Fixes the header row height instead of wrapping its text.
     *
     * @param height header height; must be positive
     * @return these props, for chaining
     */
    P headerHeight(int height);
}
