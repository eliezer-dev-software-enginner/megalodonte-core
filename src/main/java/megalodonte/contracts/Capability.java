package megalodonte.contracts;

/**
 * Features a backend can declare in its {@link BackendContract}. Most constants name a
 * portable component family ({@code TEXT}, {@code BUTTON}, {@code INPUT}, {@code TABLE}, ...)
 * or framework service ({@code REACTIVE_STATE}, {@code THEME_TOKENS}, {@code ROUTING},
 * {@code ASYNC_SCOPE}, {@code CONDITIONAL_RENDERING}, {@code LIST_RENDERING},
 * {@code CUSTOM_FONTS}). The last ones are desktop-only escape hatches:
 * {@code DESKTOP_WINDOWS} (spawning extra windows), {@code JAVAFX_NODE} (embedding raw JavaFX
 * nodes), {@code JAVAFX_CSS} (JavaFX stylesheets) and {@code KEYBOARD_SHORTCUTS}; portable
 * code should check them before use.
 */
public enum Capability {
    TEXT, BUTTON, CONTAINER, REACTIVE_STATE, THEME_TOKENS, SPACING,
    INPUT, CHECKBOX, SWITCH, SELECT, DATE_PICKER, IMAGE, PROGRESS,
    ROW, COLUMN, STACK, SCROLL, CARD, GRID, TABLE, MENU, MODAL,
    CONDITIONAL_RENDERING, LIST_RENDERING, ROUTING, ASYNC_SCOPE,
    CUSTOM_FONTS, DESKTOP_WINDOWS, JAVAFX_NODE, JAVAFX_CSS, KEYBOARD_SHORTCUTS
}
