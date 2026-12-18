package megalodonte.contracts;

import java.util.Set;
import java.util.Objects;

/** Capability declarations are promises backed by adapter tests, not inferred from class names.
 *
 * <p>Each platform backend publishes one instance (on desktop, {@code JavaFxPlatform.contract()})
 * listing the {@link Capability features} it implements, so portable code can check or
 * {@link #require(Capability)} a feature before using it instead of failing deep inside a
 * renderer.
 *
 * @param platform        backend name, for example {@code "javafx"}; used in error messages
 * @param contractVersion version of this contract the backend was written against; must be {@link #CURRENT_VERSION}
 * @param capabilities    features the backend implements; copied into an immutable set
 */
public record BackendContract(String platform, int contractVersion, Set<Capability> capabilities) {
    /** Only contract version this core accepts; bumped when the meaning of a capability changes. */
    public static final int CURRENT_VERSION = 1;
    /**
     * Validates the declaration and freezes the capability set.
     *
     * @throws NullPointerException     if {@code platform} or {@code capabilities} is null, or the set contains null
     * @throws IllegalArgumentException if {@code contractVersion} differs from {@link #CURRENT_VERSION}, so a
     *                                  backend built for another contract version fails at startup
     */
    public BackendContract {
        Objects.requireNonNull(platform);
        if (contractVersion != CURRENT_VERSION) throw new IllegalArgumentException("Unsupported contract version: " + contractVersion);
        capabilities = Set.copyOf(capabilities);
    }
    /**
     * Tells whether the backend declared a feature.
     *
     * @param capability the feature to check
     * @return {@code true} if it was declared
     */
    public boolean supports(Capability capability) { return capabilities.contains(capability); }
    /**
     * Fails fast when the backend did not declare a feature.
     *
     * @param capability the feature the caller is about to use
     * @throws UnsupportedOperationException if the feature is not declared; the message names the platform and version
     */
    public void require(Capability capability) {
        if (!supports(capability)) throw new UnsupportedOperationException(platform + " does not implement " + capability + " in contract v" + contractVersion);
    }
}
