package megalodonte.contracts;

import java.util.List;
import java.util.Optional;
import megalodonte.base.state.ReadableState;

/**
 * Platform-neutral contract for a conditional composition block.
 *
 * <p>Implemented by {@code Show}: the true content is displayed while the condition holds
 * {@code Boolean.TRUE}, otherwise the optional false content. Platforms may keep both
 * contents built and only toggle their visibility.
 *
 * @param <C> the platform component type
 */
public interface ConditionalContent<C> {
    /**
     * The reactive condition that selects the content.
     *
     * @return the condition state
     */
    ReadableState<Boolean> condition();

    /**
     * Content shown while the condition is true.
     *
     * @return the true branch
     */
    C trueContent();

    /**
     * Content shown while the condition is false, if any.
     *
     * @return the false branch, or empty when nothing is shown for false
     */
    Optional<C> falseContent();

    /**
     * Content that should be visible for the current condition value. A {@code null}
     * condition value counts as false.
     *
     * @return a new immutable list with the true content, the false content, or nothing
     */
    default List<C> activeContent() {
        if (Boolean.TRUE.equals(condition().get())) return List.of(trueContent());
        return falseContent().map(List::of).orElseGet(List::of);
    }
}
