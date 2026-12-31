package padeltournament.console;

import java.io.PrintStream;

/** General program titles and notices. */
public final class MessagePrinter {

    private final PrintStream out;

    public MessagePrinter(PrintStream out) {
        this.out = out;
    }

    public void title(String text) {
        Box.print(out, text);
        out.println();
    }

    public void tieBreaksSaved() {
        out.println();
        out.println("  [The tiebreak answers have been saved to the file.]");
        out.println("  [They will not be asked again on the next run.]");
        out.println();
    }

    public void incompleteGroups() {
        out.println("\n  >>> Some groups are missing data. All 8 are required. <<<");
    }

    public void missingPlayoffs() {
        out.println("\n  >>> Playoff results not entered. <<<");
        out.println("  >>> Add the PLAYOFFS section to the file and run again. <<<");
    }
}
