package megalodonte.base.theme;

import megalodonte.base.scale.ScaleProvider;

/**
 * Border configuration for a theme. Defines default border width and a radius
 * scale for rounded corners. All values are automatically scaled by
 * {@link ScaleProvider} to match the display DPI.
 *
 * <p>The record stores logical units; only the accessors scale, so the factor in effect
 * when a component is styled is the one used.
 *
 * @param width    default border width in pixels (scaled)
 * @param radiusSm small corner radius (scaled)
 * @param radiusMd medium corner radius (scaled)
 * @param radiusLg large corner radius (scaled)
 */
public record ThemeBorder(
        int width,
        int radiusSm,
        int radiusMd,
        int radiusLg
) {
    /**
     * Default border width, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int width() { return ScaleProvider.scale(width); }
    /**
     * Small corner radius, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int radiusSm() { return ScaleProvider.scale(radiusSm); }
    /**
     * Medium corner radius, the usual component fallback, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int radiusMd() { return ScaleProvider.scale(radiusMd); }
    /**
     * Large corner radius, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override public int radiusLg() { return ScaleProvider.scale(radiusLg); }
}
