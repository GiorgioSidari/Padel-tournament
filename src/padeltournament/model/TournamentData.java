package padeltournament.model;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Contents of the tournament file. */
public final class TournamentData {

    private final List<Group> groups;
    private final List<PlayoffOutcome> playoffOutcomes;
    private final Map<String, Integer> tieBreakAnswers;

    /**
     * @param playoffOutcomes empty list if the playoffs have not been played yet
     * @param tieBreakAnswers answers already given, in file order
     */
    public TournamentData(List<Group> groups, List<PlayoffOutcome> playoffOutcomes,
                      Map<String, Integer> tieBreakAnswers) {
        this.groups = List.copyOf(groups);
        this.playoffOutcomes = List.copyOf(playoffOutcomes);
        this.tieBreakAnswers = tieBreakAnswers;
    }

    public List<Group> groups() {
        return groups;
    }

    /** The playoff outcomes, absent if not yet entered in the file. */
    public Optional<List<PlayoffOutcome>> playoffOutcomes() {
        return Optional.of(playoffOutcomes).filter(outcomes -> !outcomes.isEmpty());
    }

    public Map<String, Integer> tieBreakAnswers() {
        return tieBreakAnswers;
    }
}
