package megalodonte.contracts;

/**
 * Free-positioned surface styling shared by native backends.
 *
 * <p>A {@code Canva} places its children at absolute coordinates, so the inherited
 * {@link LayoutPropsContract#spacingOf(int) spacingOf} has no effect. The platforms differ in
 * their defaults: without {@link #bgColor(String)} Android paints the theme
 * {@code background} color with {@code radiusMd} corners, while desktop stays transparent;
 * Android draws a border only with a positive {@link #borderWidth(int)} (or a dashed
 * border), while desktop draws it as soon as a border color is set.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface CanvaPropsContract<P> extends LayoutPropsContract<P> {
    /**
     * Sets the background color of the surface.
     *
     * @param color CSS-like color, or {@code null} for the platform default described above
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the border color; {@code null} uses the theme {@code border} color where a border is drawn.
     *
     * @param color CSS-like color, or {@code null}
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border thickness. Android rejects negative values; desktop writes the value as raw
     * pixels, without the scale factor.
     *
     * @param width border width in dp (Android) or px (desktop)
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Sets the corner radius. Zero does not square the corners: it falls back to the theme
     * {@code radiusMd}.
     *
     * @param radius corner radius in dp (Android) or px (desktop)
     * @return these props, for chaining
     */
    P borderRadius(int radius);
}
