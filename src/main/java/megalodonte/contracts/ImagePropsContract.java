package megalodonte.contracts;

/**
 * Shared image sizing API; dimensions use platform scale units.
 *
 * <p>Sizes are in dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels. Both platforms default to
 * 100 x 100 and preserve the picture's aspect ratio.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface ImagePropsContract<P> {
    /**
     * Sets a square box: width and height both become {@code size}.
     *
     * @param size width and height; must be positive when the image is built on Android
     * @return these props, for chaining
     */
    P size(double size);

    /**
     * Sets the box width.
     *
     * @param width width; must be positive when the image is built on Android
     * @return these props, for chaining
     */
    P width(double width);

    /**
     * Sets the box height.
     *
     * @param height height; must be positive when the image is built on Android
     * @return these props, for chaining
     */
    P height(double height);

    /**
     * Chooses how the picture fits the box: {@code true} (default) scales it uniformly to fit
     * inside; {@code false} stretches it to fill the box, which may distort it.
     *
     * @param preserve whether to keep the picture's aspect ratio
     * @return these props, for chaining
     */
    P preserveRatio(boolean preserve);
}
