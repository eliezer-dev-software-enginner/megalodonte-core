package megalodonte.base.theme;

import megalodonte.base.scale.ScaleProvider;

/**
 * Spacing scale for a theme. Provides consistent spacing values across the UI.
 * All values are automatically scaled by {@link ScaleProvider} to match the display DPI.
 *
 * @param xs extra-small spacing
 * @param sm small spacing
 * @param md medium spacing
 * @param lg large spacing
 * @param xl extra-large spacing
 */
public record ThemeSpacing(
        int xs,
        int sm,
        int md,
        int lg,
        int xl
) {
    /**
     * Extra-small spacing, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int xs() { return ScaleProvider.scale(xs); }
    /**
     * Small spacing, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int sm() { return ScaleProvider.scale(sm); }
    /**
     * Medium spacing, scaled by the current {@link ScaleProvider} factor on every call
     * (16 at factor 1.25 returns 20).
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int md() { return ScaleProvider.scale(md); }
    /**
     * Large spacing, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int lg() { return ScaleProvider.scale(lg); }
    /**
     * Extra-large spacing, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int xl() { return ScaleProvider.scale(xl); }
}
