package megalodonte.contracts;

import megalodonte.base.state.ReadableState;
import megalodonte.common_platform.ButtonSize;
import megalodonte.common_platform.ButtonStyle;
import megalodonte.common_platform.ButtonVariant;

/**
 * Shared button appearance API.
 *
 * <p>A button has three independent axes: the {@link ButtonVariant variant} picks the
 * accent color from the theme, the {@link ButtonStyle style} decides how that accent is
 * applied (background, border or label) and the {@link ButtonSize size} picks the default
 * font size and padding. Explicit colors, border and padding override those defaults.
 * Lengths are in dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels.
 *
 * <p>Defaults: {@code PRIMARY}, {@code FILLED}, {@code MEDIUM}, wrap-content width, height
 * defined by text and padding, theme {@code radiusMd} corners.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface ButtonPropsContract<P> {
    /**
     * Overrides the variant accent color. Because the accent also drives the OUTLINED border
     * and the OUTLINED/TEXT label, this is not only a background color. A reactive color set
     * with {@link #bgColor(ReadableState)} wins while its value is non-null.
     *
     * @param color CSS-like color (for example {@code "#07529B"}), or {@code null} to go back to the variant color
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Binds the accent color to a state; the button is restyled whenever it changes. While the
     * state holds {@code null}, the fixed {@link #bgColor(String)} or the variant color is used.
     * A gradient set on a FILLED button takes precedence over this color.
     *
     * @param color source of the accent color
     * @return these props, for chaining
     */
    P bgColor(ReadableState<String> color);

    /**
     * Sets the border color, which otherwise follows the accent color. It does not turn the
     * border on by itself for FILLED and TEXT buttons: those also need
     * {@link #borderWidth(int)}.
     *
     * @param color CSS-like color, or {@code null} to use the accent color
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border width. Zero or less means "style default": the theme border width for
     * OUTLINED buttons (at least 1 on Android) and no border for FILLED and TEXT.
     *
     * @param width border width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Sets the corner radius. Zero or less does not square the corners: it falls back to the
     * theme {@code radiusMd}.
     *
     * @param radius corner radius in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderRadius(int radius);

    /**
     * Makes the button as wide as its parent allows instead of wrapping its label.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Fixes the button height instead of letting text, padding and size preset define it.
     * Android rejects zero or negative values; desktop ignores them.
     *
     * @param height height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P height(int height);

    /**
     * Sets how the accent color is applied: as background (FILLED), as border and label
     * (OUTLINED) or as label only (TEXT).
     *
     * @param style the style; {@code null} fails when the button is styled
     * @return these props, for chaining
     */
    P style(ButtonStyle style);

    /**
     * Sets the semantic variant, which picks the theme accent color.
     *
     * @param variant the variant; {@code null} fails when the button is styled
     * @return these props, for chaining
     */
    P variant(ButtonVariant variant);

    /**
     * Picks the font size and default padding preset: SMALL = font 13, padding 4/10;
     * MEDIUM = 14, 8/16; LARGE = 16, 11/22 (vertical/horizontal).
     *
     * @param size the size; {@code null} fails when the preset is resolved
     * @return these props, for chaining
     */
    P size(ButtonSize size);

    /**
     * Uses the theme primary color (the default variant).
     *
     * @return these props, for chaining
     */
    P primary();

    /**
     * Uses the theme secondary color.
     *
     * @return these props, for chaining
     */
    P secondary();

    /**
     * Uses the theme success color.
     *
     * @return these props, for chaining
     */
    P success();

    /**
     * Uses the theme warning color.
     *
     * @return these props, for chaining
     */
    P warning();

    /**
     * Uses the theme danger color, for destructive actions.
     *
     * @return these props, for chaining
     */
    P danger();

    /**
     * Uses a transparent accent; a FILLED ghost button shows its label in the theme secondary
     * text color.
     *
     * @return these props, for chaining
     */
    P ghost();

    /**
     * Uses the theme secondary text color. Android also disables the native button; on desktop
     * this variant only changes the colors and the button still receives clicks.
     *
     * @return these props, for chaining
     */
    P disabled();

    /**
     * Accent color as background with a white label (the default style).
     *
     * @return these props, for chaining
     */
    P filled();

    /**
     * Transparent background with an accent-colored border and label.
     *
     * @return these props, for chaining
     */
    P outlined();

    /**
     * Transparent background, no border, accent-colored label.
     *
     * @return these props, for chaining
     */
    P text();

    /**
     * Places the button icon after the label instead of before it.
     *
     * @return these props, for chaining
     */
    P iconOnRight();
}
