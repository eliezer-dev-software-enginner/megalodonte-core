package megalodonte.contracts;

/** Shared fixed-cell wrapping grid layout. */
public interface GridFlowPropsContract<P> {
    P tileSize(double width, double height);
    P minWidth(double width);
    P spacingOf(int units);
    P spacingVertical(int units);
    P spacingHorizontal(int units);
    P centerHorizontally();
}
