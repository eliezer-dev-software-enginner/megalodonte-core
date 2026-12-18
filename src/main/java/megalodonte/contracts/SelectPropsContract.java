package megalodonte.contracts;

/**
 * Shared selection control appearance and search options.
 *
 * <p>Styles a dropdown that picks one option. Lengths are in dp on Android and in logical
 * units on desktop, multiplied there by the {@link megalodonte.base.scale.ScaleProvider}
 * factor into pixels. Unset box values fall back to the theme ({@code surface} background,
 * {@code border} color and width, {@code radiusMd} corners).
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface SelectPropsContract<P> {
    /**
     * Renders a text field that filters the options as the user types instead of a plain
     * dropdown.
     *
     * @return these props, for chaining
     */
    P searchable();

    /**
     * Disables the control so the selection cannot be changed. There is no setter to re-enable it.
     *
     * @return these props, for chaining
     */
    P disable();

    /** Expands the selection control to the width offered by its parent.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Sets the box background.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code surface} color
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the border color.
     *
     * @param color CSS-like color, or {@code null} for the theme {@code border} color
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border width; 0 uses the theme width.
     *
     * @param width border width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Sets the corner radius; 0 uses the theme {@code radiusMd}.
     *
     * @param radius corner radius in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderRadius(int radius);

    /**
     * Fixes the control height instead of the native height.
     *
     * @param height height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P height(int height);

    /**
     * Sets the minimum width of the control.
     *
     * @param width minimum width in dp (Android, rounded to a whole dp) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P minWidth(double width);

    /**
     * Caps the control width, also when the parent offers more space.
     *
     * @param width maximum width in dp (Android, rounded to a whole dp) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P maxWidth(double width);

    /**
     * Sets the same inner padding on all four sides. An Android spinner keeps at least 36dp
     * on the right to leave room for its arrow.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingAll(int units);

    /**
     * Sets the top inner padding.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingTop(int units);

    /**
     * Sets the right inner padding; on an Android spinner values below 36dp are raised to 36dp.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingRight(int units);

    /**
     * Sets the bottom ("down") inner padding.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingDown(int units);

    /**
     * Sets the left inner padding.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingLeft(int units);
}
