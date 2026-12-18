package megalodonte.common_platform;

/** Cor semântica do botão — eixo independente do estilo visual (ButtonStyle).
 *
 * <p>Semantic color of a button, mapped to the active theme: {@code PRIMARY} (the default),
 * {@code SECONDARY}, {@code SUCCESS}, {@code WARNING} and {@code DANGER} use the theme color
 * of the same name; {@code GHOST} uses a transparent accent and a FILLED ghost button shows its
 * label in the theme secondary text color; {@code DISABLED} uses the secondary text color and,
 * on Android, also disables the native button (on desktop it only changes the colors, so the
 * button still receives clicks). An explicit {@code bgColor} replaces the
 * variant color. */
    public enum ButtonVariant {
        PRIMARY, SECONDARY, SUCCESS, WARNING, DANGER, GHOST, DISABLED
    }