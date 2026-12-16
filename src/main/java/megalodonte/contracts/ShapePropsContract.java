package megalodonte.contracts;

/**
 * Appearance of a decorative shape ({@code Square}, {@code Circle}): fill,
 * optional gradient and border. Shapes have no children; to put an icon on
 * one, layer both in a {@code Stack}, which centers its children.
 *
 * <pre>{@code
 * new Stack().children(
 *     new Square(56, new ShapeProps().bgColor("#EEF2F7").borderRadius(14)),
 *     icon)
 * }</pre>
 *
 * <p>Without {@link #bgColor(String)} or a gradient the shape uses the theme's
 * {@code hover} color. {@link #borderRadius(int)} only affects squares.
 */
public interface ShapePropsContract<P> extends GradientBackgroundContract<P> {
    P bgColor(String color);

    P borderColor(String color);

    P borderWidth(int width);

    P borderRadius(int radius);

    String getBgColor();

    String getBorderColor();

    int getBorderWidth();

    int getBorderRadius();
}
