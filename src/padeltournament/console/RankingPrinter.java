package padeltournament.console;

import padeltournament.model.Group;
import padeltournament.model.Team;
import padeltournament.model.Tier;
import padeltournament.ranking.OverallRanking;

import java.io.PrintStream;
import java.util.List;

/** Prints the group and overall rankings. */
public final class RankingPrinter {

    private final PrintStream out;

    public RankingPrinter(PrintStream out) {
        this.out = out;
    }

    public void groups(List<Group> groups) {
        groups.stream().filter(group -> !group.isEmpty()).forEach(this::group);
    }

    public void overall(OverallRanking ranking) {
        for (Tier tier : Tier.values()) {
            tier(tier, ranking.tier(tier));
        }
    }

    private void group(Group group) {
        out.println("== GROUP " + group.number() + " " + "=".repeat(55));
        out.printf("  %-3s %-30s %4s %5s %6s%n", "Pos", "Team", "W", "dSet", "dGame");
        List<Team> teams = group.teams();
        for (int i = 0; i < teams.size(); i++) {
            Team team = teams.get(i);
            out.printf("  %d.  %-30s %4d %+5d %+6d%n", i + 1, team.name(),
                    team.wins(), team.setDiff(), team.gameDiff());
        }
        out.println();
    }

    private void tier(Tier tier, List<Team> teams) {
        out.println("\n  OVERALL RANKING - " + tier + " PLACE");
        out.printf("  %-4s %-30s %4s %5s %6s  %s%n",
                "Rank", "Team", "W", "dSet", "dGame", "Group");
        out.println("  " + "-".repeat(75));
        for (int i = 0; i < teams.size(); i++) {
            Team team = teams.get(i);
            out.printf("  %d.   %-30s %4d %+5d %+6d  G%d%n", i + 1, team.name(),
                    team.wins(), team.setDiff(), team.gameDiff(), team.group());
        }
    }
}
