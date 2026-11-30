package megalodonte.contracts;

/** Shared container background and height operations. */
public interface ContainerPropsContract<P> extends LayoutPropsContract<P> {
    P bgColor(String color);
    P fillHeight();
}
