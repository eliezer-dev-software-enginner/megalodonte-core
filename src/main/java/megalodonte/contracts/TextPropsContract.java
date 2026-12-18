package megalodonte.contracts;

import megalodonte.base.state.ReadableState;
import megalodonte.base.state.State;

/**
 * Text styling API shared by native renderers.
 *
 * <p>Size, weight and color can be fixed or bound to a state; the renderer subscribes to a
 * bound state and restyles the text on every change, on the thread that sets the state.
 * A bound state wins over the fixed value while it holds a non-null value. On Android
 * setting one form clears the other; on desktop both are kept. Unset values fall back to the
 * theme: body font size, typography font family and the text tone color.
 *
 * <p>Font sizes are logical units scaled by the platform ({@link
 * megalodonte.base.scale.ScaleProvider} on desktop, sp on Android).
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface TextPropsContract<P> {
    /**
     * Sets a fixed font size.
     *
     * @param value font size in logical units; Android rejects values that are not positive
     * @return these props, for chaining
     */
    P fontSize(int value);
    /**
     * Binds the font size to a state. A {@code null} state value falls back to the fixed
     * size or the theme body size.
     *
     * @param state source of the font size
     * @return these props, for chaining
     */
    P fontSize(ReadableState<Integer> state);
    /**
     * Writable-state overload of {@link #fontSize(ReadableState)}; it exists so a {@code State}
     * argument resolves to a covariant return without casts.
     *
     * @param state source of the font size
     * @return these props, for chaining
     */
    P fontSize(State<Integer> state);
    /**
     * Fixed font size, used while no bound state provides a value.
     *
     * @return the size before scaling, or {@code null} when unset (theme body size)
     */
    Integer getFontSize();
    /**
     * Reactive font size the renderer subscribes to.
     *
     * @return the bound state, or {@code null} when none
     */
    ReadableState<Integer> getFontSizeState();

    /**
     * Sets a fixed font weight. Desktop accepts CSS weights ({@code "bold"}, {@code "600"}) and
     * maps numeric weights to registered font families through {@link
     * megalodonte.base.theme.Fonts}; Android only distinguishes {@code "bold"} (case-insensitive) from normal.
     *
     * @param value weight name, or {@code null} for normal
     * @return these props, for chaining
     */
    P fontWeight(String value);
    /**
     * Binds the font weight to a state.
     *
     * @param state source of the weight name
     * @return these props, for chaining
     */
    P fontWeight(ReadableState<String> state);
    /**
     * Writable-state overload of {@link #fontWeight(ReadableState)}.
     *
     * @param state source of the weight name
     * @return these props, for chaining
     */
    P fontWeight(State<String> state);
    /**
     * Fixed font weight, used while no bound state provides a value.
     *
     * @return the weight name, or {@code null} when unset (normal)
     */
    String getFontWeight();
    /**
     * Reactive font weight the renderer subscribes to.
     *
     * @return the bound state, or {@code null} when none
     */
    ReadableState<String> getFontWeightState();

    /**
     * Sets a fixed text color, overriding the tone color.
     *
     * @param value CSS-like color (for example {@code "#333333"}), or {@code null} to use the tone
     * @return these props, for chaining
     */
    P textColor(String value);
    /**
     * Binds the text color to a state. A {@code null} state value falls back to the fixed
     * color or the tone color.
     *
     * @param state source of the color
     * @return these props, for chaining
     */
    P textColor(ReadableState<String> state);
    /**
     * Writable-state overload of {@link #textColor(ReadableState)}.
     *
     * @param state source of the color
     * @return these props, for chaining
     */
    P textColor(State<String> state);
    /**
     * Fixed text color, used while no bound state provides a value.
     *
     * @return the color, or {@code null} when unset (tone color)
     */
    String getTextColor();
    /**
     * Reactive text color the renderer subscribes to.
     *
     * @return the bound state, or {@code null} when none
     */
    ReadableState<String> getTextColorState();

    /**
     * Sets the font family. The font must be available to the platform (bundled fonts are
     * registered with {@link megalodonte.base.theme.FontLoader}).
     *
     * @param value family name, or {@code null} for the theme typography family
     * @return these props, for chaining
     */
    P fontFamily(String value);
    /**
     * Font family override.
     *
     * @return the family, or {@code null} when the theme family applies
     */
    String getFontFamily();
    /**
     * Shortcut for {@code fontWeight("bold")}.
     *
     * @return these props, for chaining
     */
    P bold();
}
