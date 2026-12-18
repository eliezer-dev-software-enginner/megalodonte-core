package megalodonte.contracts;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * Platform-neutral contract for a layout whose reactive list can show a placeholder
 * while it is empty: {@code new Column().items(...).whenEmpty(() -> emptyCard())}.
 *
 * <p>Implemented by {@code Column} and {@code Row} on every platform. The placeholder
 * takes the place of the items inside the layout, keeping the layout's spacing and
 * alignment, and leaves when the first item arrives. The factory runs again each time
 * the list becomes empty, so every placeholder is a new component, like every item.
 *
 * <p>{@code whenEmpty} applies to the reactive list declared before it, and throws
 * {@link IllegalStateException} when there is none. Static children and lists built
 * once from a plain {@code List} are never replaced by the placeholder.
 *
 * @param <C> the platform component type
 * @param <S> the implementing layout type, returned for chaining
 */
public interface EmptyStateContract<C, S extends EmptyStateContract<C, S>> {
    /**
     * Shows a placeholder while the reactive list of this layout is empty. Calling it
     * again replaces the previous factory.
     *
     * @param factory builds the placeholder; must return a new instance each call
     * @return this layout, for chaining
     * @throws IllegalStateException if no reactive list was declared before this call
     * @throws NullPointerException  if {@code factory} is {@code null}, or returns
     *                               {@code null} while the list is empty
     */
    S whenEmpty(Supplier<? extends C> factory);

    /**
     * Selects what a reactive list shows: its items, or a single new placeholder when
     * there are no items and a factory is set. Platforms call it every time they render
     * the list, so the placeholder rule is the same everywhere.
     *
     * @param items        components of the current items, in order
     * @param emptyFactory placeholder factory, or {@code null} to show nothing when empty
     * @param <C>          the platform component type
     * @return a new immutable list with the items, the placeholder, or nothing
     * @throws NullPointerException if {@code items} is {@code null}, contains {@code null},
     *                              or the factory returns {@code null}
     */
    static <C> List<C> visibleContent(List<? extends C> items, Supplier<? extends C> emptyFactory) {
        if (!items.isEmpty() || emptyFactory == null) return List.copyOf(items);
        return List.of(Objects.requireNonNull(emptyFactory.get(), "whenEmpty factory returned null"));
    }
}
