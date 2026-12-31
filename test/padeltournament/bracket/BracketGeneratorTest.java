package padeltournament.bracket;

import org.junit.jupiter.api.Test;
import padeltournament.model.Match;
import padeltournament.model.PlayedPlayoff;
import padeltournament.model.Playoff;
import padeltournament.model.PlayoffOutcome;
import padeltournament.model.Team;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BracketGeneratorTest {

    private static final List<Team> FIRST = teams("P");
    private static final List<Team> SECOND = teams("S");
    private static final List<Team> THIRD = teams("T");
    private static final List<Team> FOURTH = teams("Q");

    @Test
    void bestSecondFacesWorstThird() {
        assertEquals(List.of(
                        new Playoff(SECOND.get(0), THIRD.get(1)),
                        new Playoff(SECOND.get(1), THIRD.get(0))),
                PlayoffGenerator.pair(SECOND, THIRD));
    }

    @Test
    void inGoldTheBestFirstFacesTheLastPlayoffWinner() {
        assertEquals(List.of(
                        new Match(FIRST.get(0), THIRD.get(0)),
                        new Match(FIRST.get(1), SECOND.get(0))),
                BracketGenerator.gold(FIRST, playedPlayoffs()).roundOf16());
    }

    @Test
    void inSilverTheBestFourthFacesTheFirstPlayoffLoser() {
        assertEquals(List.of(
                        new Match(FOURTH.get(0), THIRD.get(1)),
                        new Match(FOURTH.get(1), SECOND.get(1))),
                BracketGenerator.silver(FOURTH, playedPlayoffs()).roundOf16());
    }

    /** Playoff 1: S1 beats T2. Playoff 2: T1 beats S2. */
    private static List<PlayedPlayoff> playedPlayoffs() {
        return PlayoffGenerator.applyOutcomes(
                PlayoffGenerator.pair(SECOND, THIRD),
                List.of(PlayoffOutcome.SECOND_WINS, PlayoffOutcome.THIRD_WINS));
    }

    private static List<Team> teams(String prefix) {
        return IntStream.rangeClosed(1, 2)
                .mapToObj(i -> new Team(prefix + i, i, 0, 0, 0))
                .toList();
    }
}
