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

    /**
     * Validates and normalizes a gradient; the public factories delegate here.
     *
     * @param angle  direction in degrees, any integer; normalized into [0, 360)
     * @param colors at least two non-blank CSS-like colors, first to last
     * @throws IllegalArgumentException if fewer than two colors are given, a color is blank,
     *                                  or the angle is not a multiple of 45
     * @throws NullPointerException     if a color is null
     */
    private LinearGradient(int angle, String... colors) {
        if (colors == null || colors.length < 2)
            throw new IllegalArgumentException("A gradient needs at least two colors");
        for (String color : colors) {
            if (Objects.requireNonNull(color, "Gradient color").isBlank())
                throw new IllegalArgumentException("Blank gradient color");
        }
        // Java's % keeps the sign, so add 360 before the second %: -90 -> (-90 + 360) % 360 = 270.
        int normalized = ((angle % 360) + 360) % 360;
        if (normalized % 45 != 0)
            throw new IllegalArgumentException("Gradient angle must be a multiple of 45: " + angle);
        this.angle = normalized;
        this.colors = List.copyOf(Arrays.asList(colors));
    }

    /**
     * Gradient toward {@code angle} degrees (multiple of 45). Negative and larger angles are
     * accepted and normalized: -90 and 630 both become 270 (top to bottom).
     *
     * @param angle  direction in degrees, counter-clockwise from the right edge
     * @param colors at least two non-blank colors, evenly spaced first to last
     * @return a new immutable gradient
     * @throws IllegalArgumentException if fewer than two colors are given, a color is blank,
     *                                  or the angle is not a multiple of 45
     * @throws NullPointerException     if a color is null
     */
    public static LinearGradient of(int angle, String... colors) { return new LinearGradient(angle, colors); }

    /**
     * Left to right (angle 0).
     *
     * @param colors at least two non-blank colors, evenly spaced first to last
     * @return a new immutable gradient
     * @throws IllegalArgumentException if fewer than two colors are given or a color is blank
     * @throws NullPointerException     if a color is null
     */
    public static LinearGradient horizontal(String... colors) { return new LinearGradient(0, colors); }

    /**
     * Top to bottom (angle 270).
     *
     * @param colors at least two non-blank colors, evenly spaced first to last
     * @return a new immutable gradient
     * @throws IllegalArgumentException if fewer than two colors are given or a color is blank
     * @throws NullPointerException     if a color is null
     */
    public static LinearGradient vertical(String... colors) { return new LinearGradient(270, colors); }

    /**
     * Normalized angle in [0, 360), always a multiple of 45.
     *
     * @return the direction in degrees: 0, 45, 90, ..., 315
     */
    public int angle() { return angle; }

    /**
     * Color stops, first to last; immutable.
     *
     * @return the colors as given, at least two
     */
    public List<String> colors() { return colors; }

    /**
     * Two gradients are equal when they have the same normalized angle and the same colors in
     * the same order; color strings are compared literally ({@code "#FFF"} differs from {@code "#ffffff"}).
     *
     * @param other the object to compare with
     * @return {@code true} if {@code other} is an equal gradient
     */
    @Override public boolean equals(Object other) {
        return other instanceof LinearGradient gradient
            && gradient.angle == angle && gradient.colors.equals(colors);
    }

    /**
     * Hash consistent with {@link #equals(Object)}.
     *
     * @return a hash of the angle and colors
     */
    @Override public int hashCode() { return 31 * angle + colors.hashCode(); }

    /**
     * Debug form, for example {@code LinearGradient(270deg, [#FFF, #EEE])}.
     *
     * @return a readable description of the gradient
     */
    @Override public String toString() { return "LinearGradient(" + angle + "deg, " + colors + ")"; }
}
