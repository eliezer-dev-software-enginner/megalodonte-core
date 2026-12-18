package megalodonte.common_platform;

/** Estilo visual do botão, ortogonal à cor semântica (variant).
 *
 * <p>How a button applies its accent color (the variant color or an explicit
 * {@code bgColor}): {@code FILLED} (the default) paints it as background with a white
 * label; {@code OUTLINED} keeps a transparent background and uses it for the border (theme
 * border width when none is set) and the label; {@code TEXT} keeps a transparent background,
 * no border, and uses it only for the label. Only FILLED buttons paint a gradient. */
    public enum ButtonStyle {
        FILLED, OUTLINED, TEXT
    }