package megalodonte.contracts;

/**
 * Appearance of a decorative shape ({@code Square}, {@code Circle}): fill,
 * optional gradient and border. Shapes have no children; to put an icon on
 * one, layer both in a {@code Stack}, which centers its children.
 *
 * <pre>{@code
 * new Stack().children(
 *     new Square(56, new ShapeProps().bgColor("#EEF2F7").borderRadius(14)),
 *     icon)
 * }</pre>
 *
 * <p>Without {@link #bgColor(String)} or a gradient the shape uses the theme's
 * {@code hover} color. {@link #borderRadius(int)} only affects squares.
 *
 * <p>Lengths are in dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels. The border is drawn when
 * a positive width or a border color is set; its width then defaults to the theme border
 * width and its color to the theme {@code border} color.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface ShapePropsContract<P> extends GradientBackgroundContract<P> {
    /**
     * Sets the solid fill; a gradient takes precedence.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code hover} color
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the border color; a non-null color turns the border on.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code border} color
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border width; a positive value turns the border on.
     *
     * @param width border width; 0 means "theme width if the border is on"
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Rounds the corners of a square; circles ignore it.
     *
     * @param radius corner radius; 0 keeps square corners
     * @return these props, for chaining
     */
    P borderRadius(int radius);

    /**
     * Returns the solid fill read by the renderer.
     *
     * @return the color, or {@code null} for the theme {@code hover} color
     */
    String getBgColor();

    /**
     * Returns the border color read by the renderer.
     *
     * @return the color, or {@code null} for the theme {@code border} color
     */
    String getBorderColor();

    /**
     * Returns the border width as set.
     *
     * @return the width, 0 when unset
     */
    int getBorderWidth();

    /**
     * Returns the corner radius as set.
     *
     * @return the radius, 0 when unset (square corners)
     */
    int getBorderRadius();
}
