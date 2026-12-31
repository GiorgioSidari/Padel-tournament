package padeltournament.console;

import padeltournament.model.Team;
import padeltournament.tiebreak.TieBreakArchive;
import padeltournament.tiebreak.TieBreakKeys;
import padeltournament.tiebreak.TieBreakReferee;

import java.io.PrintStream;
import java.util.List;
import java.util.Optional;

/** Referee that uses the saved answers and asks the user for the missing ones. */
public final class ConsoleReferee implements TieBreakReferee {

    private final TieBreakArchive archive;
    private final ConsoleReader reader;
    private final PrintStream out;

    public ConsoleReferee(TieBreakArchive archive, ConsoleReader reader, PrintStream out) {
        this.archive = archive;
        this.reader = reader;
        this.out = out;
    }

    @Override
    public void startTie(int group, List<Team> teams) {
        out.println();
        out.println("  ┌─ RANKING TIEBREAK - GROUP " + group + " " + "─".repeat(29));
        out.println("  │  The following teams are tied on wins:");
        printNumberedList("    ", teams);
        out.println("  │");
        out.println("  │  [Criterion 2: HEAD-TO-HEAD]");
    }

    @Override
    public Team headToHeadWinner(int group, Team a, Team b) {
        List<Team> opponents = List.of(a, b);
        String key = TieBreakKeys.headToHead(group, a, b);

        Optional<Team> saved = savedWinner(key, opponents);
        if (saved.isPresent()) {
            out.printf("  │  %s  vs  %s  →  %s  [saved]%n",
                    a.name(), b.name(), saved.get().name());
            return saved.get();
        }

        out.println("  │  Who won the head-to-head between:");
        printNumberedList("  │    ", opponents);
        out.print("  │  Enter 1 or 2: ");
        return askWinner(key, opponents);
    }

    @Override
    public void reportDifferenceTie(List<Team> teams) {
        out.println("  │");
        out.println("  │  [Criteria 3+4: identical set and game difference for:]");
        for (Team team : teams) {
            out.printf("  │    - %s  (dSet=%+d, dGame=%+d)%n",
                    team.name(), team.setDiff(), team.gameDiff());
        }
    }

    @Override
    public Team coinTossWinner(int group, int position, List<Team> teams) {
        String key = TieBreakKeys.coinToss(group, position, teams);

        Optional<Team> saved = savedWinner(key, teams);
        if (saved.isPresent()) {
            out.printf("  │  [Coin toss] Winner: %s  [saved]%n", saved.get().name());
            return saved.get();
        }

        out.println("  │");
        out.println("  │  [Criterion 5: COIN TOSS]");
        out.println("  │  Complete tie. Who won the coin toss?");
        printNumberedList("  │    ", teams);
        out.print("  │  Enter the number of the winning team: ");
        return askWinner(key, teams);
    }

    @Override
    public void endTie() {
        out.println("  └" + "─".repeat(65));
    }

    private Optional<Team> savedWinner(String key, List<Team> teams) {
        return archive.find(key, teams.size()).map(number -> teams.get(number - 1));
    }

    private Team askWinner(String key, List<Team> teams) {
        int number = reader.readInt(1, teams.size());
        archive.add(key, number);
        return teams.get(number - 1);
    }

    private void printNumberedList(String indent, List<Team> teams) {
        for (int i = 0; i < teams.size(); i++) {
            out.printf("%s%d) %s%n", indent, i + 1, teams.get(i).name());
        }
    }
}
