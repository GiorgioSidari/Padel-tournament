package padeltournament.ranking;

import org.junit.jupiter.api.Test;
import padeltournament.model.Group;
import padeltournament.model.Team;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GroupSorterTest {

    private static final Set<String> CYCLE = Set.of("A>B", "B>C", "C>A");

    @Test
    void onlyWinsCountWithoutTies() {
        assertEquals(List.of("B", "A"), sort(new FakeReferee(Set.of(), List.of()),
                team("A", 1, 9, 9), team("B", 2, -9, -9)));
    }

    @Test
    void headToHeadPrevailsOverDifferences() {
        assertEquals(List.of("B", "A"), sort(new FakeReferee(Set.of("B>A"), List.of()),
                team("A", 2, 5, 5), team("B", 2, 0, 0)));
    }

    @Test
    void amongThreeTeamsTheNumberOfHeadToHeadWinsCounts() {
        assertEquals(List.of("C", "B", "A"),
                sort(new FakeReferee(Set.of("C>A", "C>B", "B>A"), List.of()),
                        team("A", 2, 0, 0), team("B", 2, 0, 0), team("C", 2, 0, 0)));
    }

    @Test
    void cycleIsResolvedBySetThenGameDifference() {
        assertEquals(List.of("C", "B", "A"), sort(new FakeReferee(CYCLE, List.of()),
                team("A", 2, 1, 3), team("B", 2, 1, 4), team("C", 2, 2, 0)));
    }

    @Test
    void completeTieIsResolvedByOneCoinTossPerPosition() {
        FakeReferee referee = new FakeReferee(CYCLE, List.of("B", "C"));

        assertEquals(List.of("B", "C", "A"), sort(referee,
                team("A", 2, 0, 0), team("B", 2, 0, 0), team("C", 2, 0, 0)));
        assertTrue(referee.coinTossesUsedUp());
    }

    private static List<String> sort(FakeReferee referee, Team... teams) {
        Group sorted = new GroupSorter(referee).sort(new Group(1, List.of(teams)));
        return sorted.teams().stream().map(Team::name).toList();
    }

    private static Team team(String name, int wins, int setDiff, int gameDiff) {
        return new Team(name, 1, wins, setDiff, gameDiff);
    }
}
