package megalodonte.contracts;

/**
 * Common fluent layout operations used by rows, columns and containers.
 *
 * <p>Lengths are in dp on Android and in logical units on desktop, multiplied there by the
 * {@link megalodonte.base.scale.ScaleProvider} factor into pixels. Unset padding differs by
 * platform: desktop layouts use the theme {@code padding().xs()} on every side not set,
 * Android layouts use 0.
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface LayoutPropsContract<P> {
    /**
     * Sets the padding of all four sides. The platforms differ when combined with per-side
     * setters: desktop overwrites every side (last call wins), while Android treats it as a
     * base that per-side values always override, so after {@code paddingTop(4).paddingAll(16)}
     * the top is 16 on desktop and 4 on Android.
     *
     * @param units padding; zero or more
     * @return these props, for chaining
     */
    P paddingAll(int units);

    /**
     * Sets the gap between consecutive children (horizontal in a row, vertical in a column);
     * the first child gets no gap. Default 0.
     *
     * @param units gap; zero or more
     * @return these props, for chaining
     */
    P spacingOf(int units);

    /**
     * Sets a fixed (preferred) width.
     *
     * @param units width; values of zero or less are ignored on desktop and rejected (negative) on Android
     * @return these props, for chaining
     */
    P width(double units);

    /**
     * Sets a fixed height; desktop pins minimum, preferred and maximum height to it.
     *
     * @param units height; values of zero or less are ignored on desktop and rejected (negative) on Android
     * @return these props, for chaining
     */
    P height(double units);

    /**
     * Sets the minimum width the layout may shrink to.
     *
     * @param units minimum width; zero or more
     * @return these props, for chaining
     */
    P minWidth(double units);

    /**
     * Caps the width, also when the layout fills its parent, so it never exceeds this value
     * on a wide window.
     *
     * @param units maximum width; zero or more
     * @return these props, for chaining
     */
    P maxWidth(double units);

    /**
     * Caps the height, also when the layout fills its parent.
     *
     * @param units maximum height; zero or more
     * @return these props, for chaining
     */
    P maxHeight(double units);

    /**
     * Registers a click listener on the whole layout. The callback runs on the UI thread
     * (the JavaFX Application Thread on desktop, the main thread on Android); a later call
     * replaces the previous callback.
     *
     * @param callback action to run on click, or {@code null} for none
     * @return these props, for chaining
     */
    P onClick(Runnable callback);
}
