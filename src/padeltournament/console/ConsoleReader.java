package padeltournament.console;

import padeltournament.TournamentException;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/** Reads the user's answers from the console. */
public final class ConsoleReader {

    private final Scanner scanner;
    private final PrintStream out;

    public ConsoleReader(InputStream in, PrintStream out) {
        this.scanner = new Scanner(in, StandardCharsets.UTF_8);
        this.out = out;
    }

    /** Repeats the prompt until it gets an integer within the bounds, inclusive. */
    public int readInt(int min, int max) {
        while (scanner.hasNextLine()) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Not a number: prompt again, as for an out-of-range value.
            }
            out.printf("  │  Enter a number between %d and %d: ", min, max);
        }
        throw new TournamentException("input ended before all tiebreaks were answered.");
    }
}
