package megalodonte.base.theme;

import megalodonte.base.scale.ScaleProvider;

/**
 * Typography configuration for a theme. Defines font sizes for the type scale
 * and an optional font family name. All sizes are automatically scaled by
 * {@link ScaleProvider} to match the display DPI.
 *
 * <p>The record stores logical units; only the size accessors scale, and
 * {@link #fontFamily()} is returned unchanged.
 *
 * @param fontFamily name of the font family (e.g. "Roboto"), or {@code null}
 *                    to use the platform default. The actual font file must be
 *                    loaded before this name becomes usable — see {@link FontLoader}.
 * @param title      font size for titles (scaled)
 * @param subtitle   font size for subtitles (scaled)
 * @param body       font size for body text (scaled)
 * @param small      font size for small/caption text (scaled)
 */
public record ThemeTypography(String fontFamily, int title, int subtitle, int body, int small) {

    /**
     * Convenience constructor for themes that don't customize the font family.
     *
     * @param title    font size for titles, in logical units
     * @param subtitle font size for subtitles, in logical units
     * @param body     font size for body text, in logical units
     * @param small    font size for small/caption text, in logical units
     */
    public ThemeTypography(int title, int subtitle, int body, int small) {
        this(null, title, subtitle, body, small);
    }

    /**
     * Title font size, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override
    public int title() { return ScaleProvider.scale(title); }

    /**
     * Subtitle font size, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override
    public int subtitle() { return ScaleProvider.scale(subtitle); }

    /**
     * Body font size, the fallback for text without an explicit size, scaled by the current {@link ScaleProvider} factor on every call
     * (16 at factor 1.25 returns 20).
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override
    public int body() { return ScaleProvider.scale(body); }

    /**
     * Small/caption font size, scaled by the current {@link ScaleProvider} factor on every call.
     *
     * @return the scaled value in pixels, rounded to the nearest integer
     */
    @Override
    public int small() { return ScaleProvider.scale(small); }
}
