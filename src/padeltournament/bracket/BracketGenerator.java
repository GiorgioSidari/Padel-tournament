package padeltournament.bracket;

import padeltournament.model.Bracket;
import padeltournament.model.Match;
import padeltournament.model.PlayedPlayoff;
import padeltournament.model.Team;

import java.util.List;
import java.util.stream.IntStream;

/** Round of 16 of the GOLD and SILVER brackets. */
public final class BracketGenerator {

    private BracketGenerator() {
    }

    /** Art. 10: the no. 1 first faces the winner of the last playoff, and so on. */
    public static Bracket gold(List<Team> firsts, List<PlayedPlayoff> playoffs) {
        int last = playoffs.size() - 1;
        List<Match> roundOf16 = IntStream.range(0, firsts.size())
                .mapToObj(i -> new Match(firsts.get(i), playoffs.get(last - i).winner()))
                .toList();
        return new Bracket("GOLD", 10, roundOf16);
    }

    /** Art. 11: the no. 1 fourth faces the loser of the first playoff, and so on. */
    public static Bracket silver(List<Team> fourths, List<PlayedPlayoff> playoffs) {
        List<Match> roundOf16 = IntStream.range(0, fourths.size())
                .mapToObj(i -> new Match(fourths.get(i), playoffs.get(i).loser()))
                .toList();
        return new Bracket("SILVER", 11, roundOf16);
    }
}
