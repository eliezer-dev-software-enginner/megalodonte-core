package megalodonte.contracts;

/** Shared image sizing API; dimensions use platform scale units. */
public interface ImagePropsContract<P> {
    P size(double size);
    P width(double width);
    P height(double height);
    P preserveRatio(boolean preserve);
}
