package megalodonte.base.theme;

/**
 * Contract for a theme. Implement this to create a custom theme.
 *
 * <pre>{@code
 * public class MyTheme implements ThemeInterface {
 *     public ThemeColors colors() { return new ThemeColors(...); }
 *     public ThemeTypography typography() { return new ThemeTypography(...); }
 *     public ThemeSpacing spacing() { return new ThemeSpacing(...); }
 *     public ThemePadding padding() { return new ThemePadding(...); }
 *     public ThemeBorder border() { return new ThemeBorder(...); }
 * }
 *
 * // Apply it via ThemeManager (from megalodonte-theme):
 * ThemeManager.setTheme(new MyTheme());
 * }</pre>
 *
 * <p>Components call these accessors every time they style a node, so return the same
 * values on each call. The size-bearing records ({@link ThemeTypography},
 * {@link ThemeSpacing}, {@link ThemePadding}, {@link ThemeBorder}) take logical units and
 * apply {@link megalodonte.base.scale.ScaleProvider} in their accessors.
 */
public interface ThemeInterface {
    /**
     * Semantic color palette used as fallback when a component sets no explicit color.
     *
     * @return the theme colors
     */
    ThemeColors colors();
    /**
     * Font family and type scale used for text without an explicit size or family.
     *
     * @return the theme typography
     */
    ThemeTypography typography();
    /**
     * Gap scale between children.
     *
     * @return the theme spacing
     */
    ThemeSpacing spacing();
    /**
     * Inner padding scale; {@code xs} is the default padding of desktop components whose sides are unset.
     *
     * @return the theme padding
     */
    ThemePadding padding();
    /**
     * Default border width and corner radii; {@code radiusMd} is the usual fallback radius.
     *
     * @return the theme border
     */
    ThemeBorder border();
}
