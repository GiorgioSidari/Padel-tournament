package padeltournament.ranking;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Sorts a list and splits it into groups of tied elements. */
final class TieGroups {

    private TieGroups() {
    }

    /** The sort is stable: tied elements keep their original order. */
    static <T> List<List<T>> sortAndGroup(List<T> elements, Comparator<? super T> criterion) {
        List<List<T>> groups = new ArrayList<>();
        for (T element : elements.stream().sorted(criterion).toList()) {
            if (groups.isEmpty() || criterion.compare(lastGroup(groups).get(0), element) != 0) {
                groups.add(new ArrayList<>());
            }
            lastGroup(groups).add(element);
        }
        return groups;
    }

    private static <T> List<T> lastGroup(List<List<T>> groups) {
        return groups.get(groups.size() - 1);
    }
}
