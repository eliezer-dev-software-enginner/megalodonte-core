/**
 * Platform-neutral core of Megalodonte: observable state, theme tokens, the scale policy,
 * runtime configuration and the contracts implemented by the desktop (JavaFX) and Android
 * backends. It must not depend on any UI toolkit; the build verifies this.
 */
module megalodonte.core {
    exports megalodonte.base.state;
    exports megalodonte.base.theme;
    exports megalodonte.base.scale;
    exports megalodonte.contracts;
    exports megalodonte.config;
    exports megalodonte.common_platform;
}
