package padeltournament.ranking;

import padeltournament.model.Group;
import padeltournament.model.Team;
import padeltournament.model.Tier;

import java.util.List;
import java.util.Optional;

/** Rankings across groups, one for each placement tier (art. 8). */
public final class OverallRanking {

    private final List<Group> sortedGroups;

    public OverallRanking(List<Group> sortedGroups) {
        this.sortedGroups = List.copyOf(sortedGroups);
    }

    /** The teams in the tier, best first; complete ties keep the group order. */
    public List<Team> tier(Tier tier) {
        return sortedGroups.stream()
                .map(group -> group.teamIn(tier))
                .flatMap(Optional::stream)
                .sorted(RankingCriteria.WINS_AND_DIFFERENCES)
                .toList();
    }
}
