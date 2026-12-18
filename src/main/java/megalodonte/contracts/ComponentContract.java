package megalodonte.contracts;

/**
 * Common contract implemented by platform components.
 *
 * @param <C> the platform component base type
 */
public interface ComponentContract<C> {
    /** Binds this component to a platform-neutral reference and returns itself.
     *  The reference is filled immediately, while the tree is being built, so a parent can
     *  reach the child later (for example in an event handler). The cast to {@code T} is not
     *  checked; a reference of the wrong component type fails when its value is read.
     *
     * @param reference holder that receives this component
     * @param <T> the component type the reference expects
     * @return this component, so the call can be chained inside a children list
     */
    <T extends C> C ref(RefContract<T> reference);
}
