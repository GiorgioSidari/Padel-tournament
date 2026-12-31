package padeltournament.console;

import padeltournament.model.PlayedPlayoff;
import padeltournament.model.Playoff;

import java.io.PrintStream;
import java.util.List;

/** Prints the playoff matchups and results. */
public final class PlayoffPrinter {

    private final PrintStream out;

    public PlayoffPrinter(PrintStream out) {
        this.out = out;
    }

    public void matchups(List<Playoff> playoffs) {
        out.println();
        Box.print(out, "PLAYOFFS 2nd vs 3rd (art.9)");
        out.println("\n  Matchups:");
        for (int i = 0; i < playoffs.size(); i++) {
            Playoff playoff = playoffs.get(i);
            out.printf("    PO.%d:  %-30s (2nd #%d)   vs   %-30s (3rd #%d)%n",
                    i + 1, playoff.second().name(), i + 1,
                    playoff.third().name(), playoffs.size() - i);
        }
    }

    public void results(List<PlayedPlayoff> played) {
        out.println("\n  Results:");
        for (int i = 0; i < played.size(); i++) {
            PlayedPlayoff playedPlayoff = played.get(i);
            out.printf("    PO.%d:  %-28s vs %-28s  =>  %s%n", i + 1,
                    playedPlayoff.playoff().second().name(),
                    playedPlayoff.playoff().third().name(),
                    playedPlayoff.winner().name());
        }
    }
}
