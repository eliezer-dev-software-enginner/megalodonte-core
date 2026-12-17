package megalodonte.contracts;

/** Shared selection control appearance and search options. */
public interface SelectPropsContract<P> {
    P searchable();
    P disable();
    /** Expands the selection control to the width offered by its parent.
     * @return this props object for fluent configuration
     */
    P fillWidth();
    P bgColor(String color);
    P borderColor(String color);
    P borderWidth(int width);
    P borderRadius(int radius);
    P height(int height);
    P minWidth(double width);
    P maxWidth(double width);
    P paddingAll(int units);
    P paddingTop(int units);
    P paddingRight(int units);
    P paddingDown(int units);
    P paddingLeft(int units);
}
