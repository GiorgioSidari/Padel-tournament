import torneopadel.GeneratoreTorneo;
import torneopadel.TorneoException;

import java.io.IOException;
import java.nio.file.Path;

/**
 * CAMPLUS PADEL CUP 2026 - punto di ingresso del programma.
 *
 * <p>Uso: {@code java TorneoPadel <file.txt>}
 */
public final class TorneoPadel {

    private TorneoPadel() {
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Uso: java TorneoPadel <file.txt>");
            System.exit(1);
        }

        try {
            new GeneratoreTorneo(System.in, System.out).esegui(Path.of(args[0]));
        } catch (TorneoException e) {
            terminaConErrore(e.getMessage());
        } catch (IOException e) {
            terminaConErrore("impossibile leggere o scrivere il file: " + e);
        }
    }

    private static void terminaConErrore(String messaggio) {
        System.out.flush();
        System.err.println("Errore: " + messaggio);
        System.exit(1);
    }
}
