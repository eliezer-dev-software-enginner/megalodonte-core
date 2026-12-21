package megalodonte.base.theme;

import java.util.Objects;
import megalodonte.base.state.State;

/**
 * Process-wide holder of the active theme. Components read {@link #theme()} when they apply
 * styles, and hosts subscribe to {@link #state()} to restyle views when the theme changes.
 * There is no default theme: {@link #theme()} returns {@code null} until
 * {@link #setTheme(ThemeInterface)} is called, so set one before building components.
 */
public final class ThemeManager {
    // Starts null; State's equality check means setting the same theme instance again notifies nobody.
    private static final State<ThemeInterface> current = State.of(null);

    /** Not instantiable: the theme is global state. */
    private ThemeManager() { }

    /**
     * Replaces the active theme and synchronously notifies {@link #state()} subscribers,
     * on the calling thread; call it on the UI thread when views are already shown.
     *
     * @param theme the new theme; must not be null
     * @throws NullPointerException if {@code theme} is null
     */
    public static void setTheme(ThemeInterface theme) { current.set(Objects.requireNonNull(theme)); }

    /**
     * Returns the active theme.
     *
     * @return the theme, or {@code null} before the first {@link #setTheme(ThemeInterface)}
     */
    public static ThemeInterface theme() { return current.get(); }

    /**
     * Alias of {@link #theme()} kept for callers using JavaBeans-style names.
     *
     * @return the theme, or {@code null} before the first {@link #setTheme(ThemeInterface)}
     */
    public static ThemeInterface getTheme() { return theme(); }

    /**
     * Exposes the observable theme so views can restyle on change. The state is the live
     * holder: calling {@code set} on it bypasses the null check of
     * {@link #setTheme(ThemeInterface)}.
     *
     * @return the state holding the active theme
     */
    public static State<ThemeInterface> state() { return current; }

    /** Compatibility entry point. Host code should apply native fonts itself.
     *  Applies the theme font family to a platform scene through the styler installed with
     *  {@link ThemePlatform#install}. Does nothing when the scene is null, no theme is set
     *  or the theme has no font family.
     *
     * @param scene the native scene (a JavaFX {@code Scene} on desktop)
     * @throws UnsupportedOperationException if no scene styler was installed
     */
    @Deprecated public static void applyFontFamily(Object scene) {
        if (scene == null || theme() == null || theme().typography().fontFamily() == null
            || theme().typography().fontFamily().isBlank()) return;
        ThemePlatform.styleScene(scene);
    }
}
