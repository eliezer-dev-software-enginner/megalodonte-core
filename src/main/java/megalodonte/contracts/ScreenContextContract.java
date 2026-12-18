package megalodonte.contracts;

import java.util.Map;

/**
 * Navigation available to a routed screen on every platform. Desktop and
 * Android screens receive an implementation in their constructor
 * ({@code ScreenFactory}), so a screen written against this contract navigates
 * the same way on both.
 *
 * <p>Paths are route identifications as declared in the route table, with
 * dynamic segments filled in: {@code "DETAILS/42"} for {@code "DETAILS/${id}"}.
 *
 * <p>Navigation runs synchronously on the UI thread: the target screen is created, rendered
 * and receives {@code onMount} before the call returns. A path that matches no route throws
 * before the current screen is touched.
 */
public interface ScreenContextContract {
    /** Shows the route in the current window, keeping the way back.
     *  The "way back" exists only on Android, where the current screen is pushed on the back
     *  stack and the system Back button returns to it. Desktop has no history: the current
     *  screen of the window is destroyed ({@code onDestroy}) and replaced, even when the
     *  path is the one already shown (Android ignores navigation to the current path).
     *
     * @param path route identification with parameter values, for example {@code "DETAILS/42"}
     */
    void navigate(String path);

    /**
     * Shows the route and forgets the rest: on desktop it closes the other
     * windows, on Android it clears the back stack.
     * On desktop the route is shown in the main window, even when called from a spawned window,
     * and every spawned window's screen receives {@code onDestroy} before its window closes.
     *
     * @param path route identification with parameter values
     */
    void navigateAndCloseOthers(String path);

    /**
     * Values of the dynamic segments ({@code ${name}}) of the current route.
     *
     * @return parameter values keyed by segment name, for example {@code {id=42}}; empty for a route without parameters
     */
    Map<String, String> getParams();
}
