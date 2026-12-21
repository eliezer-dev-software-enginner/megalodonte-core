package megalodonte.base.state;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Interface for list-based state that maps data items to UI components.
 * Used for reactive list rendering (analogous to React's list rendering).
 *
 * <p>Implementations observe {@link #getState()} and keep one component per item,
 * rebuilding only the components whose item changed; the platform list component
 * then reads {@link #getComponents()} to update its children.
 *
 * @param <T> the data item type
 * @param <C> the component type
 */
public interface ForEachState<T, C> {
    /**
     * Returns the components currently built for the items, in item order.
     *
     * @return the rendered components; implementations may return a snapshot copy
     */
    List<C> getComponents();

    /**
     * Returns the list state that drives the components.
     *
     * @return the observed list state
     */
    ReadableState<List<T>> getState();

    /**
     * Maps a list of data items to components using the given factory. This is a
     * one-shot, non-reactive helper: later changes to the items are not tracked.
     *
     * @param items   the data items
     * @param factory function to create a component from each item
     * @param <T>     the data item type
     * @param <C>     the component type
     * @return a new mutable list of created components, in item order
     */
    static <T, C> List<C> map(List<T> items, Function<T, C> factory) {
        return items.stream().map(factory).collect(Collectors.toList());
    }
}
