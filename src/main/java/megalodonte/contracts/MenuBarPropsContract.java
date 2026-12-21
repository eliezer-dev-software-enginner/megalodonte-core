package megalodonte.contracts;

/**
 * Shared padding API for platform menu bars.
 *
 * <p>Unlike other layouts, a menu bar defaults to 0 padding on every side so it sits flush
 * with the window edges (Android also clears the toolbar's own content insets). Values are in
 * dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface MenuBarPropsContract<P> {
    /**
     * Sets the same padding on all four sides of the bar.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingAll(int units);

    /**
     * Sets the top padding.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingTop(int units);

    /**
     * Sets the right padding.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingRight(int units);

    /**
     * Sets the bottom ("down") padding.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingDown(int units);

    /**
     * Sets the left padding.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingLeft(int units);
}
