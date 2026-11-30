package megalodonte.contracts;

import megalodonte.base.state.ReadableState;
import megalodonte.base.state.State;

/** Text styling API shared by native renderers. */
public interface TextPropsContract<P> {
    P fontSize(int value);
    P fontSize(ReadableState<Integer> state);
    P fontSize(State<Integer> state);
    Integer getFontSize();
    ReadableState<Integer> getFontSizeState();

    P fontWeight(String value);
    P fontWeight(ReadableState<String> state);
    P fontWeight(State<String> state);
    String getFontWeight();
    ReadableState<String> getFontWeightState();

    P textColor(String value);
    P textColor(ReadableState<String> state);
    P textColor(State<String> state);
    String getTextColor();
    ReadableState<String> getTextColorState();

    P fontFamily(String value);
    String getFontFamily();
    P bold();
}
