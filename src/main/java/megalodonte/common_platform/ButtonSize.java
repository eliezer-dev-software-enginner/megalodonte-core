package megalodonte.common_platform;

/** Tamanho do botão — eixo independente de variant (cor) e style (preenchimento).
 *
 * <p>Button size preset, independent of the variant (color) and the style (fill). Each
 * size picks a default font size and padding used while the button has no explicit font
 * size or padding: {@code SMALL} = font 13, padding 4 vertical / 10 horizontal;
 * {@code MEDIUM} (the default) = font 14, padding 8 / 16; {@code LARGE} = font 16,
 * padding 11 / 22. Lengths are dp on Android and scaled logical units on desktop. */
public enum ButtonSize {
    SMALL, MEDIUM, LARGE
}