package padeltournament.ranking;

import org.junit.jupiter.api.Test;
import padeltournament.model.Group;
import padeltournament.model.Team;
import padeltournament.model.Tier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OverallRankingTest {

    @Test
    void sortsByWinsSetsGamesAndFinallyGroup() {
        Team a = new Team("A", 1, 2, 1, 1);
        Team b = new Team("B", 2, 2, 1, 1);
        Team c = new Team("C", 3, 2, 1, 5);
        Team d = new Team("D", 4, 2, 3, 0);
        Team e = new Team("E", 5, 3, -1, -1);

        assertEquals(List.of(e, d, c, a, b), ranking(a, b, c, d, e).tier(Tier.FIRST));
    }

    @Test
    void ignoresGroupsWithoutTeamsInTheTier() {
        assertEquals(List.of(),
                ranking(new Team("A", 1, 0, 0, 0)).tier(Tier.SECOND));
    }

    private static OverallRanking ranking(Team... firsts) {
        return new OverallRanking(List.of(firsts).stream()
                .map(first -> new Group(first.group(), List.of(first)))
                .toList());
    }
}
