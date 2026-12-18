package megalodonte.contracts;

/**
 * Shared card sizing, background, border and padding.
 *
 * <p>A card is a rounded, elevated box around content. Lengths are in dp on Android and in
 * logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels. Unset values fall back to
 * the theme: corner radius {@code radiusMd}, border color {@code border} and padding
 * {@code padding().xs()} on every side not set explicitly. The default background is the
 * theme {@code surface} color on Android and the theme {@code background} color on desktop.
 * Desktop reads the size flags once when the card is built, so set them before passing the
 * props to the card.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface CardPropsContract<P> {
    /**
     * Makes the card as tall as its parent; it wins over {@link #height(int)}.
     *
     * @return these props, for chaining
     */
    P fillHeight();

    /**
     * Makes the card as wide as its parent; it wins over {@link #width(int)}.
     *
     * @return these props, for chaining
     */
    P fillWidth();

    /**
     * Sets a fixed height, ignored while {@link #fillHeight()} is on.
     *
     * @param height height in dp (Android) or scaled logical units (desktop); Android rejects values that are not positive
     * @return these props, for chaining
     */
    P height(int height);

    /**
     * Sets a fixed width, ignored while {@link #fillWidth()} is on.
     *
     * @param width width in dp (Android) or scaled logical units (desktop); Android rejects values that are not positive
     * @return these props, for chaining
     */
    P width(int width);

    /**
     * Fractional overload of {@link #width(int)}; Android rounds it to a whole dp
     * (so {@code 0.4} rounds to 0 and is rejected).
     *
     * @param width width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P width(double width);

    /**
     * Sets the solid background color; a background gradient takes precedence.
     *
     * @param color CSS-like color, or {@code null} for the theme default described above
     * @return these props, for chaining
     */
    P bgColor(String color);

    /**
     * Sets the border color; {@code null} uses the theme {@code border} color. On Android a
     * non-null color alone already turns the border on, with the theme border width.
     *
     * @param color CSS-like color, or {@code null}
     * @return these props, for chaining
     */
    P borderColor(String color);

    /**
     * Sets the border thickness; a positive value turns the border on.
     *
     * @param width border width in dp (Android) or scaled logical units (desktop); 0 means no explicit width
     * @return these props, for chaining
     */
    P borderWidth(int width);

    /**
     * Rounds all corners equally. Zero does not square the corners: it means "use the theme
     * radius" ({@code radiusMd}).
     *
     * @param radius corner radius in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P borderRadius(int radius);

    /** Shadow depth in dp/px; 0 draws a flat card. Platforms pick a default when unset.
     *  Both platforms default to 4 and reject negative values. Android passes the value to
     *  {@code View.setElevation}; desktop draws a drop shadow whose blur is twice the elevation
     *  (four times on hover), so the default 4 gives an 8px shadow that grows to 16px.
     *
     * @param elevation shadow depth, zero or more
     * @return these props, for chaining
     * @throws IllegalArgumentException if {@code elevation} is negative
     */
    P elevation(int elevation);

    /**
     * Sets the same padding on all four sides, replacing per-side values set earlier.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingAll(int units);

    /**
     * Sets the top padding; unset sides use the theme padding {@code xs}.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingTop(int units);

    /**
     * Sets the right padding; unset sides use the theme padding {@code xs}.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingRight(int units);

    /**
     * Sets the bottom ("down") padding; unset sides use the theme padding {@code xs}.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingDown(int units);

    /**
     * Sets the left padding; unset sides use the theme padding {@code xs}.
     *
     * @param units padding in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P paddingLeft(int units);
}
