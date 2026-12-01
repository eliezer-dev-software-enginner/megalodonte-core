package megalodonte.contracts;

/** Free-positioned surface styling shared by native backends. */
public interface CanvaPropsContract<P> extends LayoutPropsContract<P> {
    P bgColor(String color);
    P borderColor(String color);
    P borderWidth(int width);
    P borderRadius(int radius);
}
