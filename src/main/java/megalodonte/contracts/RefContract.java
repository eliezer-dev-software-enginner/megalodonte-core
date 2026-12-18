package megalodonte.contracts;

/**
 * Platform-neutral mutable reference to a composed value.
 *
 * <p>Analogous to React's {@code useRef}: pass it to {@link ComponentContract#ref} while
 * building the tree, then read {@link #current()} later (for example in an event handler)
 * to reach that component. Not thread-safe: use it on the UI thread.
 *
 * @param <T> the type of the referenced value
 */
public interface RefContract<T> {
    /**
     * Returns the referenced value.
     *
     * @return the value bound last, or {@code null} before any binding
     */
    T current();

    /**
     * Replaces the referenced value; components call it when bound with {@code ref(...)}.
     *
     * @param value the new value, possibly {@code null}
     */
    void setCurrent(T value);
}
