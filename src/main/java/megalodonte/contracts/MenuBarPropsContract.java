package megalodonte.contracts;

/** Shared padding API for platform menu bars. */
public interface MenuBarPropsContract<P> {
    P paddingAll(int units);
    P paddingTop(int units);
    P paddingRight(int units);
    P paddingDown(int units);
    P paddingLeft(int units);
}
