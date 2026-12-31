package padeltournament.model;

import java.util.List;
import java.util.Optional;

/** A group; once sorted, its teams are in ranking order. */
public record Group(int number, List<Team> teams) {

    public Group {
        teams = List.copyOf(teams);
    }

    public boolean isEmpty() {
        return teams.isEmpty();
    }

    public boolean isComplete() {
        return teams.size() >= TournamentRules.TEAMS_PER_GROUP;
    }

    /** The team placed in the given tier, if the group has enough teams. */
    public Optional<Team> teamIn(Tier tier) {
        return teams.stream().skip(tier.index()).findFirst();
    }
}
