import padeltournament.TournamentException;
import padeltournament.TournamentRunner;

import java.io.IOException;
import java.nio.file.Path;

/**
 * CAMPLUS PADEL CUP 2026 - program entry point.
 *
 * <p>Usage: {@code java PadelTournament <file.txt>}
 */
public final class PadelTournament {

    private PadelTournament() {
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java PadelTournament <file.txt>");
            System.exit(1);
        }

        try {
            new TournamentRunner(System.in, System.out).run(Path.of(args[0]));
        } catch (TournamentException e) {
            exitWithError(e.getMessage());
        } catch (IOException e) {
            exitWithError("cannot read or write the file: " + e);
        }
    }

    private static void exitWithError(String message) {
        System.out.flush();
        System.err.println("Error: " + message);
        System.exit(1);
    }
}
