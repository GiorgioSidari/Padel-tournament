package torneopadel.console;

import torneopadel.TorneoException;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/** Legge le risposte dell'utente dalla console. */
public final class LettoreConsole {

    private final Scanner scanner;
    private final PrintStream out;

    public LettoreConsole(InputStream in, PrintStream out) {
        this.scanner = new Scanner(in, StandardCharsets.UTF_8);
        this.out = out;
    }

    /** Ripete la richiesta finché non riceve un intero compreso tra gli estremi, inclusi. */
    public int leggiIntero(int min, int max) {
        while (scanner.hasNextLine()) {
            try {
                int valore = Integer.parseInt(scanner.nextLine().trim());
                if (valore >= min && valore <= max) {
                    return valore;
                }
            } catch (NumberFormatException e) {
                // Non è un numero: si ripete la richiesta come per un valore fuori intervallo.
            }
            out.printf("  │  Inserisci un numero tra %d e %d: ", min, max);
        }
        throw new TorneoException("input terminato prima di aver risposto a tutti i tie-break.");
    }
}
