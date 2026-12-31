package padeltournament.bracket;

import padeltournament.model.PlayedPlayoff;
import padeltournament.model.Playoff;
import padeltournament.model.PlayoffOutcome;
import padeltournament.model.Team;

import java.util.List;
import java.util.stream.IntStream;

/** Playoffs between second- and third-placed teams (art. 9). */
public final class PlayoffGenerator {

    private PlayoffGenerator() {
    }

    /** Pairs the best second with the worst third, and so on. */
    public static List<Playoff> pair(List<Team> seconds, List<Team> thirds) {
        int last = thirds.size() - 1;
        return IntStream.range(0, seconds.size())
                .mapToObj(i -> new Playoff(seconds.get(i), thirds.get(last - i)))
                .toList();
    }

    public static List<PlayedPlayoff> applyOutcomes(List<Playoff> playoffs,
                                                       List<PlayoffOutcome> outcomes) {
        return IntStream.range(0, playoffs.size())
                .mapToObj(i -> new PlayedPlayoff(playoffs.get(i), outcomes.get(i)))
                .toList();
    }
}
