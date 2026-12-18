package megalodonte.base.theme;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;

/**
 * Transitional host hooks for source-compatible font loading and scene styling.
 *
 * <p>The core module must not depend on a UI toolkit, so {@link FontLoader} and
 * {@link ThemeManager#applyFontFamily(Object)} call these hooks and the platform host
 * (for example {@code JavaFxPlatform.initialize()} on desktop) installs the real
 * implementations at startup. Until then both hooks throw.
 */
public final class ThemePlatform {
    // Placeholders that fail loudly, so a missing install is not mistaken for "no fonts found".
    private static ToIntFunction<String> fonts = path -> { throw new UnsupportedOperationException("Custom font discovery requires a platform font loader"); };
    private static Consumer<Object> scenes = scene -> { throw new UnsupportedOperationException("Scene font styling requires a platform adapter"); };

    /** Not instantiable: only static hooks. */
    private ThemePlatform() { }

    /**
     * Installs the platform implementations, replacing any previous ones. Call it once at
     * startup, before fonts are loaded or scenes are styled.
     *
     * @param fontLoader  loads all fonts under a classpath directory and returns how many were registered; must not be null
     * @param sceneStyler applies the active theme's font family to a native scene; must not be null
     * @throws NullPointerException if either argument is null
     */
    public static void install(ToIntFunction<String> fontLoader, Consumer<Object> sceneStyler) {
        fonts = Objects.requireNonNull(fontLoader);
        scenes = Objects.requireNonNull(sceneStyler);
    }

    /**
     * Delegates to the installed font loader.
     *
     * @param path classpath directory holding the font files
     * @return the number of fonts registered
     * @throws UnsupportedOperationException if no loader was installed
     */
    static int loadFonts(String path) { return fonts.applyAsInt(path); }

    /**
     * Delegates to the installed scene styler.
     *
     * @param scene the native scene to style
     * @throws UnsupportedOperationException if no styler was installed
     */
    static void styleScene(Object scene) { scenes.accept(scene); }
}
