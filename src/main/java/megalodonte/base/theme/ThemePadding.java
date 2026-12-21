package megalodonte.base.theme;

import megalodonte.base.scale.ScaleProvider;

/**
 * Padding scale for a theme. Provides default padding values for components.
 * All values are automatically scaled by {@link ScaleProvider} to match the display DPI.
 *
 * @param xs extra-small padding; the desktop {@code Paddable} props use it for every unset side
 * @param sm small padding
 * @param md medium padding
 * @param lg large padding
 * @param xl extra-large padding
 */
public record ThemePadding(
        int xs,
        int sm,
        int md,
        int lg,
        int xl
) {
    /**
     * Extra-small padding, the default for unset sides of desktop components, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int xs() { return ScaleProvider.scale(xs); }
    /**
     * Small padding, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int sm() { return ScaleProvider.scale(sm); }
    /**
     * Medium padding, scaled by the current {@link ScaleProvider} factor on every call
     * (16 at factor 1.25 returns 20).
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int md() { return ScaleProvider.scale(md); }
    /**
     * Large padding, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int lg() { return ScaleProvider.scale(lg); }
    /**
     * Extra-large padding, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int xl() { return ScaleProvider.scale(xl); }
}
