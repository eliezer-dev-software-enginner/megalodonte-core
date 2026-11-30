package megalodonte.contracts;

/** Input methods shared by desktop and Android. */
public interface InputPropsContract<P> {
    P placeHolder(String text);
    P editable(boolean editable);
    P disable();
    P width(int width);
    P height(int height);
    P fillWidth();
}
