package megalodonte.contracts;

import megalodonte.base.state.ReadableState;
import megalodonte.common_platform.ButtonSize;
import megalodonte.common_platform.ButtonStyle;
import megalodonte.common_platform.ButtonVariant;

/** Shared button appearance API. */
public interface ButtonPropsContract<P> {
    P bgColor(String color);
    P bgColor(ReadableState<String> color);
    P borderColor(String color);
    P borderWidth(int width);
    P borderRadius(int radius);
    P fillWidth();
    P height(int height);
    P style(ButtonStyle style);
    P variant(ButtonVariant variant);
    P size(ButtonSize size);
    P primary();
    P secondary();
    P success();
    P warning();
    P danger();
    P ghost();
    P disabled();
    P filled();
    P outlined();
    P text();
    P iconOnRight();
}
