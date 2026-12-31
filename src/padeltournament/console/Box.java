package padeltournament.console;

import java.io.PrintStream;

/** A title enclosed in a frame. */
final class Box {

    private static final int MARGIN = 2;

    private Box() {
    }

    static void print(PrintStream out, String text) {
        String border = "═".repeat(text.length() + 2 * MARGIN);
        String margin = " ".repeat(MARGIN);
        out.println("╔" + border + "╗");
        out.println("║" + margin + text + margin + "║");
        out.println("╚" + border + "╝");
    }
}
