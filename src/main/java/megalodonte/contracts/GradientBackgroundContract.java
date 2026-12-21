package megalodonte.contracts;

import megalodonte.common_platform.LinearGradient;

/**
 * Props whose component can paint a linear gradient as its background.
 * When a gradient is set it takes precedence over any solid background color.
 *
 * <pre>{@code
 * new CardProps().bgGradient("#07529B", "#00345F")          // left to right
 * new ButtonProps().bgGradient(270, "#07529B", "#00345F")   // top to bottom
 * new ContainerProps().bgGradient(LinearGradient.vertical("#FFF", "#EEE"))
 * }</pre>
 *
 * @param <P> the implementing props type, returned by the setters for chaining
 */
public interface GradientBackgroundContract<P> {
    /**
     * Sets the background gradient, replacing any previous one. It takes precedence over the
     * solid background color; some components restrict where it is painted (buttons paint it
     * only in the FILLED style, containers still prefer a background image).
     *
     * @param gradient the gradient to paint; must not be null
     * @return these props, for chaining
     * @throws NullPointerException if {@code gradient} is null
     */
    P bgGradient(LinearGradient gradient);

    /**
     * Returns the configured gradient, as set, regardless of component-specific rules.
     *
     * @return the gradient, or {@code null} when the solid color is used
     */
    LinearGradient getBgGradient();

    /**
     * Left to right, colors evenly spaced.
     *
     * @param colors at least two non-blank CSS-like colors, first to last
     * @return these props, for chaining
     * @throws IllegalArgumentException if fewer than two colors are given or a color is blank
     */
    default P bgGradient(String... colors) { return bgGradient(LinearGradient.horizontal(colors)); }

    /**
     * Toward {@code angle} degrees: 0 = left to right, 270 = top to bottom; multiple of 45.
     * The angle runs counter-clockwise, so 90 is bottom to top.
     *
     * @param angle  direction in degrees; normalized into [0, 360)
     * @param colors at least two non-blank CSS-like colors, first to last
     * @return these props, for chaining
     * @throws IllegalArgumentException if the angle is not a multiple of 45, fewer than two
     *                                  colors are given, or a color is blank
     */
    default P bgGradient(int angle, String... colors) { return bgGradient(LinearGradient.of(angle, colors)); }

    /**
     * Tells renderers whether to paint the gradient instead of the solid color.
     *
     * @return {@code true} when a gradient is set
     */
    default boolean hasBgGradient() { return getBgGradient() != null; }
}
