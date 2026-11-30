package megalodonte.contracts;

/** Shared card sizing, background, border and padding. */
public interface CardPropsContract<P> {
    P fillHeight();
    P fillWidth();
    P height(int height);
    P width(int width);
    P width(double width);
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
