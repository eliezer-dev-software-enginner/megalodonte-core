package megalodonte.common_platform;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Platform-neutral linear gradient used as a component background.
 *
 * <p>The angle says where the colors run toward, counter-clockwise from the
 * right edge: 0 = left to right, 90 = bottom to top, 180 = right to left,
 * 270 = top to bottom. Only multiples of 45 are accepted, because that is what
 * every backend can draw natively (Android's GradientDrawable is limited to
 * eight directions). Colors are evenly spaced, first to last.
 */
public final class LinearGradient {
    private final int angle;
    private final List<String> colors;

    private LinearGradient(int angle, String... colors) {
        if (colors == null || colors.length < 2)
            throw new IllegalArgumentException("A gradient needs at least two colors");
        for (String color : colors) {
            if (Objects.requireNonNull(color, "Gradient color").isBlank())
                throw new IllegalArgumentException("Blank gradient color");
        }
        int normalized = ((angle % 360) + 360) % 360;
        if (normalized % 45 != 0)
            throw new IllegalArgumentException("Gradient angle must be a multiple of 45: " + angle);
        this.angle = normalized;
        this.colors = List.copyOf(Arrays.asList(colors));
    }

    /** Gradient toward {@code angle} degrees (multiple of 45). */
    public static LinearGradient of(int angle, String... colors) { return new LinearGradient(angle, colors); }

    /** Left to right. */
    public static LinearGradient horizontal(String... colors) { return new LinearGradient(0, colors); }

    /** Top to bottom. */
    public static LinearGradient vertical(String... colors) { return new LinearGradient(270, colors); }

    /** Normalized angle in [0, 360), always a multiple of 45. */
    public int angle() { return angle; }

    /** Color stops, first to last; immutable. */
    public List<String> colors() { return colors; }

    @Override public boolean equals(Object other) {
        return other instanceof LinearGradient gradient
            && gradient.angle == angle && gradient.colors.equals(colors);
    }

    @Override public int hashCode() { return 31 * angle + colors.hashCode(); }

    @Override public String toString() { return "LinearGradient(" + angle + "deg, " + colors + ")"; }
}
