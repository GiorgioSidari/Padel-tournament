package padeltournament.console;

import padeltournament.model.Bracket;
import padeltournament.model.Match;
import padeltournament.model.Team;

import java.io.PrintStream;
import java.util.List;

/** Prints a bracket, first as a list of round-of-16 matches and then as a tree. */
public final class BracketPrinter {

    private static final int NAME_WIDTH = 26;
    private static final String TEAM_FORMAT = "  %-" + NAME_WIDTH + "s %-4s  ";
    private static final int BOX_WIDTH = TEAM_FORMAT.formatted("", "").length();
    private static final int TITLE_WIDTH = 92;
    private static final String SEMIFINAL_LINE = "─".repeat(69);

    private final PrintStream out;

    public BracketPrinter(PrintStream out) {
        this.out = out;
    }

    public void print(Bracket bracket) {
        out.println();
        Box.print(out, "%s TOURNAMENT - ROUND OF 16 (art.%d)"
                .formatted(bracket.name(), bracket.article()));
        out.println();
        printList(bracket.roundOf16());
        out.println();
        printTree(bracket);
    }

    private void printList(List<Match> roundOf16) {
        out.printf("  %-7s %-30s     %-30s%n", "Match", "Team A", "Team B");
        out.println("  " + "-".repeat(75));
        for (int i = 0; i < roundOf16.size(); i++) {
            Match roundOf16Match = roundOf16.get(i);
            out.printf("  R16.%d   %-30s vs  %-30s%n",
                    i + 1, roundOf16Match.teamA().name(), roundOf16Match.teamB().name());
        }
    }

    private void printTree(Bracket bracket) {
        printTreeTitle(bracket.name());

        out.println("  ┌─ SEMIFINAL 1 " + SEMIFINAL_LINE);
        out.println("  │");
        printQuarterfinal(bracket, 1, "  │   ┌─ ", "  │   │", "  │   │   ");
        out.println("  │   │");
        printQuarterfinal(bracket, 4, "  │   └─ ", "  │", "  │       ");
        out.println("  │");

        out.println("  └─────────── FINAL ─── Winner SF1  vs  Winner SF2");
        out.println("  ┌───────────");
        out.println("  │");

        out.println("  └─ SEMIFINAL 2 " + SEMIFINAL_LINE);
        out.println();
        printQuarterfinal(bracket, 2, "      ┌─ ", "      │", "      │   ");
        out.println("      │");
        printQuarterfinal(bracket, 3, "      └─ ", "", "          ");
    }

    private void printTreeTitle(String name) {
        String border = "═".repeat(TITLE_WIDTH);
        out.println("  ╔" + border + "╗");
        out.println("  ║" + center(name + " BRACKET - ROUND OF 16", TITLE_WIDTH) + "║");
        out.println("  ╚" + border + "╝");
        out.println();
    }

    /** Quarterfinal n pits the winners of match n and its mirror (1-8, 2-7, 3-6, 4-5). */
    private void printQuarterfinal(Bracket bracket, int number,
                              String titlePrefix, String separator, String indent) {
        int mirrored = bracket.roundOf16().size() + 1 - number;
        out.printf("%sQUARTERFINAL %d (Winner R16.%d vs Winner R16.%d)%n",
                titlePrefix, number, number, mirrored);
        out.println(separator);
        printMatch(bracket.roundOf16Match(number), indent);
        out.println(separator);
        printMatch(bracket.roundOf16Match(mirrored), indent);
        out.println(separator);
    }

    private void printMatch(Match match, String indent) {
        String border = "─".repeat(BOX_WIDTH);
        out.println(indent + "┌" + border + "┐");
        printRow(teamRow(match.teamA()), indent);
        printRow("          vs", indent);
        printRow(teamRow(match.teamB()), indent);
        out.println(indent + "└" + border + "┘");
    }

    private void printRow(String content, String indent) {
        out.printf("%s│%-" + BOX_WIDTH + "s│%n", indent, content);
    }

    private static String teamRow(Team team) {
        return TEAM_FORMAT.formatted(
                truncate(team.name(), NAME_WIDTH), "(G" + team.group() + ")");
    }

    private static String center(String text, int width) {
        int padding = Math.max(0, width - text.length());
        int left = padding / 2;
        return " ".repeat(left) + text + " ".repeat(padding - left);
    }

    private static String truncate(String text, int max) {
        return text.length() <= max ? text : text.substring(0, max - 2) + "..";
    }
}
