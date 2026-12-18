package megalodonte.contracts;

/**
 * Input methods shared by desktop and Android.
 *
 * <p>Styles a single-line or multiline text field. Lengths are in dp on Android and in
 * logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels. Android rejects
 * non-positive sizes and negative borders or paddings with
 * {@link IllegalArgumentException}; desktop ignores sizes of zero or less. Unset values keep
 * the platform look: theme colors, border and {@code xs} padding on desktop; the native
 * field (or Material box) on Android, where a background, border color, width or radius
 * turns the themed box on.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface InputPropsContract<P> {
    /**
     * Sets the hint shown while the field is empty, in the theme placeholder color.
     *
     * @param text hint text, or {@code null} for none
     * @return these props, for chaining
     */
    P placeHolder(String text);

    /**
     * Allows or blocks typing. A non-editable field still looks enabled and can be focused and
     * its text selected and copied; compare {@link #disable()}.
     *
     * @param editable {@code false} to make the text read-only
     * @return these props, for chaining
     */
    P editable(boolean editable);

    /**
     * Disables the field (grayed out, no focus or input). There is no setter to re-enable it.
     *
     * @return these props, for chaining
     */
    P disable();

    /**
     * Fixes the field width instead of filling the parent.
     *
     * @param width width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P width(int width);

    /**
     * Fixes the field height.
     *
     * @param height height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P height(int height);

    /**
     * Makes the field as wide as its parent (the Android default), undoing {@link #width(int)}.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Limits how wide the field can grow.
     *
     * @param width maximum width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P maxWidth(int width);

    /**
     * Sets a minimum height, useful for multiline fields.
     *
     * @param height minimum height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P minHeight(int height);

    /**
     * Sets a maximum height.
     *
     * @param height maximum height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P maxHeight(int height);

    /**
     * Makes the field as tall as its parent.
     *
     * @return these props, for chaining
     */
    P fillHeight();

    /**
     * Sets the field background.
     *
     * @param color CSS-like color, or {@code null} for the platform default
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the border color.
     *
     * @param color CSS-like color, or {@code null} for the theme default
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border width; 0 keeps the default (the theme width).
     *
     * @param width border width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Sets the corner radius; 0 keeps the default (theme {@code radiusMd}).
     *
     * @param radius corner radius in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderRadius(int radius);

    /**
     * Sets the same inner padding on all four sides.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingAll(int units);

    /**
     * Sets the top inner padding; other sides keep their default unless set.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingTop(int units);

    /**
     * Sets the right inner padding; other sides keep their default unless set.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingRight(int units);

    /**
     * Sets the bottom ("down") inner padding; other sides keep their default unless set.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingDown(int units);

    /**
     * Sets the left inner padding; other sides keep their default unless set.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingLeft(int units);
}
