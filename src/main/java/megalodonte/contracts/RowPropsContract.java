package megalodonte.contracts;

/** Shared row alignment and sizing operations. */
public interface RowPropsContract<P> extends LayoutPropsContract<P> {
    P bgColor(String color);
    P fillWidth();
    P fillHeight();
    P hugWidth();
    P centerHorizontally();
    P centerVertically();
}
