package megalodonte.contracts;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import megalodonte.base.state.State;

/**
 * Native date field formatting, value and appearance shared by platforms.
 *
 * <p>The field shows the selected date with the configured formatter (ISO
 * {@code yyyy-MM-dd} on Android, the JavaFX locale default on desktop, when unset) and opens
 * the native calendar. Lengths are in dp on Android and in logical units on desktop,
 * multiplied there by the {@link megalodonte.base.scale.ScaleProvider} factor into pixels.
 * Unset box colors fall back to the theme ({@code surface} background, {@code border}
 * color, {@code radiusMd} corners).
 *
 * @param <P> the implementing props type, returned by every setter for chaining
 */
public interface DatePickerPropsContract<P> {
    /**
     * Sets how the date is displayed and, when editable, parsed back from typed text.
     *
     * @param formatter the formatter
     * @return these props, for chaining
     */
    P formatter(DateTimeFormatter formatter);

    /**
     * Stores the locale used by later {@link #pattern(String)} calls. It does not change a
     * formatter that was already built, so call it before {@code pattern(String)}.
     *
     * @param locale locale for month and day names
     * @return these props, for chaining
     */
    P locale(Locale locale);

    /**
     * Sets the hint shown while no date is selected, in the theme placeholder color.
     *
     * @param text hint text, or {@code null} for none
     * @return these props, for chaining
     */
    P placeHolder(String text);

    /**
     * Nullable overload of {@link #editable(boolean)}. The meaning of {@code null} differs:
     * desktop keeps the JavaFX default (editable), Android treats it as {@code false}.
     *
     * @param editable whether the date can be typed, or {@code null}
     * @return these props, for chaining
     */
    P editable(Boolean editable);

    /**
     * Chooses whether the date can be typed as well as picked from the calendar. When typing
     * is off the date can only be picked. The default differs: desktop fields are editable,
     * Android fields are not.
     *
     * @param editable {@code true} to allow typing
     * @return these props, for chaining
     */
    P editable(boolean editable);

    /**
     * Binds the selected date to a state in both directions: its value preselects the date
     * and every pick (or valid edit) is written back to it.
     *
     * @param state the state holding the selected date
     * @return these props, for chaining
     */
    P value(State<LocalDate> state);

    /**
     * Builds the formatter from a {@link DateTimeFormatter#ofPattern(String, Locale)}
     * pattern, using the locale given earlier with {@link #locale(Locale)} or the default
     * locale.
     *
     * @param pattern pattern such as {@code "dd/MM/yyyy"}
     * @return these props, for chaining
     * @throws IllegalArgumentException if the pattern is invalid
     */
    P pattern(String pattern);

    /**
     * Builds the formatter from a pattern and also stores {@code locale} for later
     * {@link #pattern(String)} calls.
     *
     * @param pattern pattern such as {@code "d MMM yyyy"}
     * @param locale  locale for month and day names
     * @return these props, for chaining
     * @throws IllegalArgumentException if the pattern is invalid
     */
    P pattern(String pattern, Locale locale);

    /**
     * Sets the text size; unset uses the theme body size.
     *
     * @param size font size in logical units, scaled by the platform (sp on Android)
     * @return these props, for chaining
     */
    P fontSize(int size);

    /**
     * Fixes the field height instead of the native height.
     *
     * @param height height in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P height(int height);

    /**
     * Fixes the field width instead of the native width.
     *
     * @param width width in dp (Android) or scaled logical units (desktop)
     * @return these props, for chaining
     */
    P width(int width);

    /**
     * Sets the text color, overriding the theme text color.
     *
     * @param color CSS-like color, or {@code null} for the theme color
     * @return these props, for chaining
     */
    P color(String color);

    /**
     * Sets the field background.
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
     * Sets the same inner padding on all four sides.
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
     * Sets the right inner padding.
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
