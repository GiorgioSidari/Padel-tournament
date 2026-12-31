package padeltournament.tiebreak;

import padeltournament.model.Team;

import java.util.List;

/**
 * Builds the keys that identify answers in the file.
 * Changing their format makes previously saved answers unreadable.
 */
public final class TieBreakKeys {

    private TieBreakKeys() {
    }

    public static String headToHead(int group, Team a, Team b) {
        return "G%d_SD_%s_vs_%s".formatted(group, normalize(a), normalize(b));
    }

    public static String coinToss(int group, int position, List<Team> teams) {
        Team first = teams.get(0);
        Team last = teams.get(teams.size() - 1);
        return "G%d_MON_%d_%s_%s".formatted(
                group, position, normalize(first), normalize(last));
    }

    private static String normalize(Team team) {
        return team.name().replaceAll("[^a-zA-Z0-9]", "_");
    }
}
