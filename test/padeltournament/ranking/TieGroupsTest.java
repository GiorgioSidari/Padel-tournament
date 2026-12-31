package padeltournament.ranking;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TieGroupsTest {

    @Test
    void groupsTiesKeepingTheOriginalOrder() {
        List<List<String>> groups = TieGroups.sortAndGroup(
                List.of("ccc", "b", "aaa", "zz"), Comparator.comparingInt(String::length));

        assertEquals(List.of(List.of("b"), List.of("zz"), List.of("ccc", "aaa")), groups);
    }

    @Test
    void emptyListHasNoGroups() {
        assertEquals(List.of(),
                TieGroups.sortAndGroup(List.<String>of(), Comparator.naturalOrder()));
    }
}
