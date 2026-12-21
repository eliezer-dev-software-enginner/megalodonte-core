package megalodonte.contracts;

/**
 * Shared container background and height operations.
 *
 * <p>A container is a vertical box that adds background choices to the common layout
 * options. Only one background is painted, chosen in this order of precedence: image
 * ({@link #bgImage(String)}, when it loads), gradient, {@link #themeBackground()},
 * {@link #themeSurface()}, {@link #bgColor(String)}; with none of them the container is
 * transparent. Theme backgrounds follow theme changes at runtime.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface ContainerPropsContract<P> extends LayoutPropsContract<P> {
    /**
     * Sets a solid background color, the lowest-priority background.
     *
     * @param color CSS-like color, or {@code null} for none
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Uses a picture as background, scaled to cover the whole container and cropped around
     * its center (like CSS {@code background-size: cover}). A missing or undecodable resource
     * is ignored and the next background in the precedence order is used.
     *
     * @param path classpath resource of the image, starting with {@code /} (for example {@code "/images/header.png"})
     * @return these props, for chaining
     */
    P bgImage(String path);

    /**
     * Paints the current theme's {@code background} color and cancels {@link #themeSurface()}.
     *
     * @return these props, for chaining
     */
    P themeBackground();

    /**
     * Paints the current theme's {@code surface} color and cancels {@link #themeBackground()}.
     *
     * @return these props, for chaining
     */
    P themeSurface();

    /**
     * Makes the container as wide as its parent.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Makes the container as tall as its parent; inside a column it takes the vertical space
     * left by its siblings.
     *
     * @return these props, for chaining
     */
    P fillHeight();
}
