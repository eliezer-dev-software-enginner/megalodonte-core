package megalodonte.contracts;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

/** Deterministic route matching shared by platform navigation adapters.
 *
 * <p>Route paths are split on {@code /}. A segment written as {@code ${name}} matches any
 * non-empty value and captures it as a parameter; any other segment must match literally
 * (case-sensitive). A route matches only when it has the same number of segments as the
 * requested path, so {@code "USER/${id}"} does not match {@code "USER"} or {@code "USER/1/edit"}.
 * When several routes match, the one with the most literal segments wins: for
 * {@code "USER/new"}, the route {@code "USER/new"} (2 literals) beats {@code "USER/${id}"}
 * (1 literal). The result does not depend on the order of the routes.
 *
 * @param <R> the platform route type
 */
public final class RouteMatcher<R> {
    /**
     * A resolved route and the values of its dynamic segments.
     *
     * @param route  the matching route
     * @param params dynamic segment values keyed by name, for example {@code {id=42}} for
     *               {@code "DETAILS/${id}"} and {@code "DETAILS/42"}; immutable
     * @param <R>    the platform route type
     */
    public record Match<R>(R route, Map<String, String> params) { }
    private final List<R> routes;
    private final Function<R, String> path;
    /**
     * Creates a matcher over a snapshot of the routes; later changes to the collection are not seen.
     *
     * @param routes the declared routes; copied, must not contain null
     * @param path   extracts the path pattern (for example {@code "DETAILS/${id}"}) from a route
     * @throws NullPointerException if {@code routes} or {@code path} is null, or a route is null
     */
    public RouteMatcher(Collection<R> routes, Function<R, String> path) {
        this.routes = List.copyOf(routes); this.path = java.util.Objects.requireNonNull(path);
    }
    /**
     * Finds the most specific route for a concrete path.
     *
     * @param requested the path with parameter values filled in, for example {@code "DETAILS/42"};
     *                  an empty segment (as in {@code "DETAILS/"}) never matches a parameter
     * @return the best match, or empty when no route matches
     * @throws IllegalArgumentException if two or more routes match with the same, highest number of
     *                                  literal segments (for example {@code "a/${x}"} and {@code "${y}/b"} for {@code "a/b"})
     * @throws NullPointerException if {@code requested} is null
     */
    public Optional<Match<R>> resolve(String requested) {
        // Limit -1 keeps trailing empty segments, so "A/" has two segments and does not match "A".
        String[] values = requested.split("/", -1);
        Match<R> best = null;
        // Literal-segment count of the best match so far; -1 = no match yet.
        int specificity = -1;
        boolean ambiguous = false;
        for (R route : routes) {
            String[] pattern = path.apply(route).split("/", -1);
            if (pattern.length != values.length) continue;
            Map<String, String> params = new HashMap<>();
            int literals = 0;
            boolean matches = true;
            for (int i = 0; i < pattern.length; i++) {
                String segment = pattern[i];
                if (segment.startsWith("${") && segment.endsWith("}")) {
                    String name = segment.substring(2, segment.length() - 1);
                    if (name.isEmpty() || values[i].isEmpty()) { matches = false; break; }
                    params.put(name, values[i]);
                } else if (segment.equals(values[i])) literals++;
                else { matches = false; break; }
            }
            if (!matches || literals < specificity) continue;
            // A tie is only an error if no more specific route turns up later; a better match clears the flag.
            if (literals == specificity) { ambiguous = true; continue; }
            best = new Match<>(route, Map.copyOf(params)); specificity = literals; ambiguous = false;
        }
        if (ambiguous) throw new IllegalArgumentException("Ambiguous route: " + requested);
        return Optional.ofNullable(best);
    }
}
