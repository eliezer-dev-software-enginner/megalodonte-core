package megalodonte.contracts;

/** Input methods shared by desktop and Android. */
public interface InputPropsContract<P> {
    P placeHolder(String text);
    P editable(boolean editable);
    P disable();
    P width(int width);
    P height(int height);
    P fillWidth();
    P maxWidth(int width);
    P minHeight(int height);
    P maxHeight(int height);
    P fillHeight();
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
