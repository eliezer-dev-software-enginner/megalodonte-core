package megalodonte.base.theme;

/**
 * Loads the application's bundled font files so their family names can be used in
 * {@link ThemeTypography#fontFamily()} and text props. The actual loading is delegated to
 * the loader the platform host installed with {@link ThemePlatform#install}; the desktop
 * bootstrap calls {@link #loadAll()} at startup.
 */
public final class FontLoader {
    /** Classpath directory scanned by {@link #loadAll()}: {@code assets/fonts}. */
    public static final String DEFAULT_FONTS_DIRECTORY = "assets/fonts";

    /** Not instantiable: only static entry points. */
    private FontLoader() { }

    /**
     * Loads every font found under {@link #DEFAULT_FONTS_DIRECTORY}.
     *
     * @return the number of fonts registered by the platform loader
     * @throws UnsupportedOperationException if no platform font loader was installed
     */
    public static int loadAll() { return loadAll(DEFAULT_FONTS_DIRECTORY); }

    /**
     * Loads every font found under a resource directory. Register weighted families (for
     * example "Inter SemiBold") here before {@link Fonts#resolveWeightedFamily} names them.
     *
     * @param resourceDirectory classpath directory holding the font files
     * @return the number of fonts registered by the platform loader
     * @throws UnsupportedOperationException if no platform font loader was installed
     */
    public static int loadAll(String resourceDirectory) { return ThemePlatform.loadFonts(resourceDirectory); }
}
