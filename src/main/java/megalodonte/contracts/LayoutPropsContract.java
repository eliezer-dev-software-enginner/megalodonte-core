package megalodonte.contracts;

/** Common fluent layout operations used by rows, columns and containers. */
public interface LayoutPropsContract<P> {
    P paddingAll(int units);
    P spacingOf(int units);
    P width(double units);
    P height(double units);
    P minWidth(double units);
    P maxWidth(double units);
    P maxHeight(double units);
    P onClick(Runnable callback);
}
