package torneopadel.console;

import java.io.PrintStream;

/** Titolo racchiuso in una cornice. */
final class Riquadro {

    private static final int MARGINE = 2;

    private Riquadro() {
    }

    static void stampa(PrintStream out, String testo) {
        String bordo = "═".repeat(testo.length() + 2 * MARGINE);
        String margine = " ".repeat(MARGINE);
        out.println("╔" + bordo + "╗");
        out.println("║" + margine + testo + margine + "║");
        out.println("╚" + bordo + "╝");
    }
}
