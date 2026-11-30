package megalodonte.contracts;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import megalodonte.base.state.State;

/** Native date field formatting, value and appearance shared by platforms. */
public interface DatePickerPropsContract<P> {
    P formatter(DateTimeFormatter formatter);
    P locale(Locale locale);
    P placeHolder(String text);
    P editable(Boolean editable);
    P editable(boolean editable);
    P value(State<LocalDate> state);
    P pattern(String pattern);
    P pattern(String pattern, Locale locale);
    P fontSize(int size);
    P height(int height);
    P width(int width);
    P color(String color);
    P bgColor(String color);
    P borderColor(String color);
    P borderWidth(int width);
    P borderRadius(int radius);
    P paddingAll(int units);
    P paddingTop(int units);
    P paddingRight(int units);
    P paddingDown(int units);
    P paddingLeft(int units);
}
