package megalodonte.base.scale;

import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * Shared scale policy; platform hosts inject detection instead of importing toolkit types.
 *
 * <p>Component sizes, theme spacing, padding, borders and font sizes are written in
 * logical units and multiplied by a single process-wide factor before they reach the
 * native toolkit. The desktop host installs a detector that reads the primary screen's
 * output scale (1.25 at 125% display scaling); the Android host installs 1.0 because its
 * bridge converts dp with the display density instead. With no detector the factor is 1.0.
 * Example: with a factor of 1.25, a 16-unit padding becomes {@code scale(16) = 20} pixels.
 *
 * <p>The factor is computed lazily on first use and cached until {@link #reset()},
 * {@link #setDetector(DoubleSupplier)} or {@link #setScale(double)} changes it. Values
 * already applied to native nodes are not recomputed when the factor changes.
 */
public final class ScaleProvider {
    // null = not detected yet; factor() fills it on first use.
    private static Double scaleFactor;
    // Default detector for hosts that never install one (tests, headless tools): no scaling.
    private static DoubleSupplier detector = () -> 1.0;

    /** Not instantiable: the scale is global state accessed through static methods. */
    private ScaleProvider() { }

    /**
     * Installs the platform detector and drops the cached factor, so the next
     * {@link #factor()} call asks the new detector.
     *
     * @param value supplier of the raw display scale (for example the screen output scale); must not be null
     * @throws NullPointerException if {@code value} is null
     */
    public static synchronized void setDetector(DoubleSupplier value) { detector = Objects.requireNonNull(value); reset(); }

    /**
     * Runs detection eagerly, so the detector is not first invoked in the middle of a
     * render. Calling it again does nothing while a factor is cached.
     */
    public static synchronized void initialize() { factor(); }

    /**
     * Returns the cached factor, detecting it on first use. The detected value is clamped
     * to [0.5, 3.0]; a detector that throws, or returns NaN, an infinity, zero or a
     * negative value, yields 1.0 instead of breaking the UI.
     *
     * @return the current scale factor, always positive and finite
     */
    public static synchronized double factor() {
        if (scaleFactor == null) {
            double detected;
            try { detected = detector.getAsDouble(); } catch (RuntimeException error) { detected = 1.0; }
            // Clamp keeps a misreported DPI (e.g. 0.1 or 10) from producing unusable layouts.
            scaleFactor = Double.isFinite(detected) && detected > 0 ? Math.max(0.5, Math.min(detected, 3.0)) : 1.0;
        }
        return scaleFactor;
    }

    /**
     * Scales an integer length and rounds it to the nearest whole pixel
     * (15 at factor 1.25 is 18.75, which becomes 19).
     *
     * @param value length in logical units
     * @return the scaled length in pixels, rounded half up
     */
    public static int scale(int value) { return (int) Math.round(value * factor()); }

    /**
     * Scales a fractional length without rounding, for toolkit APIs that accept doubles.
     *
     * @param value length in logical units
     * @return the scaled length in pixels
     */
    public static double scale(double value) { return value * factor(); }

    /**
     * Overrides the detected factor (for example from a user zoom setting). The manual
     * range, [0.25, 4.0], is wider than the range accepted from the detector.
     *
     * @param value the desired factor; values outside [0.25, 4.0] are clamped
     * @throws IllegalArgumentException if {@code value} is NaN or infinite
     */
    public static synchronized void setScale(double value) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Scale must be finite");
        scaleFactor = Math.max(0.25, Math.min(value, 4.0));
    }

    /** Drops the cached or manual factor; the next {@link #factor()} call detects it again. */
    public static synchronized void reset() { scaleFactor = null; }
}
