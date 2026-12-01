package megalodonte.contracts;

/** Shared wrapping row layout and appearance. */
public interface FlowRowPropsContract<P> extends LayoutPropsContract<P> {
    P bgColor(String color);
    P verticalSpacing(double units);
    P fillWidth();
    P centerHorizontally();
}
