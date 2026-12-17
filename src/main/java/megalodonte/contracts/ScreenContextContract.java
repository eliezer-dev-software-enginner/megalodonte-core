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
 */
public interface ScreenContextContract {
    /** Shows the route in the current window, keeping the way back. */
    void navigate(String path);

    /**
     * Shows the route and forgets the rest: on desktop it closes the other
     * windows, on Android it clears the back stack.
     */
    void navigateAndCloseOthers(String path);

    /** Values of the dynamic segments ({@code ${name}}) of the current route. */
    Map<String, String> getParams();
}
