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
 */
public interface GradientBackgroundContract<P> {
    P bgGradient(LinearGradient gradient);

    LinearGradient getBgGradient();

    /** Left to right, colors evenly spaced. */
    default P bgGradient(String... colors) { return bgGradient(LinearGradient.horizontal(colors)); }

    /** Toward {@code angle} degrees: 0 = left to right, 270 = top to bottom; multiple of 45. */
    default P bgGradient(int angle, String... colors) { return bgGradient(LinearGradient.of(angle, colors)); }

    default boolean hasBgGradient() { return getBgGradient() != null; }
}
