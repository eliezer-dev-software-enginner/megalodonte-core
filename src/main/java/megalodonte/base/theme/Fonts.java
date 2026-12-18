package megalodonte.base.theme;

import java.util.Map;

/** Resolves a base font family + CSS weight token into the family name that must
 *  actually be registered via {@link FontLoader} for that weight to render —
 *  since JavaFX only synthesizes Regular/Bold, not intermediate weights. */
public final class Fonts {
    // CSS numeric weights mapped to the face suffix used in font family names.
    private static final Map<String, String> WEIGHT_SUFFIXES = Map.of(
            "100", "Thin", "200", "ExtraLight", "300", "Light",
            "400", "Regular", "500", "Medium", "600", "SemiBold",
            "700", "Bold", "800", "ExtraBold", "900", "Black"
    );

    /** Not instantiable: only static helpers. */
    private Fonts() {}

    /** e.g. ("Inter", "600") -> "Inter SemiBold". Falls back to {@code baseFamily}
     *  unchanged if the weight is unrecognized, "normal", "bold", or blank.
     *  Weight 400 also returns {@code baseFamily}: the regular face is expected
     *  under the plain family name. The keyword "bold" is left for the toolkit to
     *  synthesize, while "700" asks for a registered "Bold" family explicitly.
     *
     * @param baseFamily family name as configured in the theme or props; returned as is when null or blank
     * @param weight CSS numeric weight token ({@code "100"} to {@code "900"}), surrounding spaces ignored
     * @return the family name to request from the toolkit for that weight */
    public static String resolveWeightedFamily(String baseFamily, String weight) {
        if (baseFamily == null || baseFamily.isBlank() || weight == null || weight.isBlank()) {
            return baseFamily;
        }
        String suffix = WEIGHT_SUFFIXES.get(weight.trim());
        if (suffix == null || suffix.equals("Regular")) return baseFamily;
        return baseFamily + " " + suffix;
    }
}