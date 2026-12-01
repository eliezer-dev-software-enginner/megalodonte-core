package megalodonte.contracts;

/** Shared native table sizing and color roles. */
public interface SimpleTablePropsContract<P> {
    P maxWidth(double width);
    P maxHeight(double height);
    P bgColor(String color);
    P headerBgColor(String color);
    P headerTextColor(String color);
    P borderColor(String color);
    P borderWidth(int width);
    P borderRadius(int radius);
    P striped(boolean striped);
    P rowEvenColor(String color);
    P rowOddColor(String color);
    P rowHoverColor(String color);
    P selectionColor(String color);
    P focusColor(String color);
    P rowTextColor(String color);
    P separatorColor(String color);
    P headerHeight(int height);
}
