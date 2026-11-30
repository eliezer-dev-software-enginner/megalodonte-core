package megalodonte.contracts;

/** Shared column alignment and sizing operations. */
public interface ColumnPropsContract<P> extends LayoutPropsContract<P> {
    P bgColor(String color);
    P fillWidth();
    P fillHeight();
    P centerHorizontally();
    P centerVertically();
}
