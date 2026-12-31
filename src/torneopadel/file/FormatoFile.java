package torneopadel.file;

import java.util.Optional;

/** Elementi di sintassi comuni a tutte le sezioni del file. */
final class FormatoFile {

    static final String SEPARATORE = " ; ";

    private static final String COMMENTO = "#";

    private FormatoFile() {
    }

    static boolean commento(String riga) {
        return riga.trim().startsWith(COMMENTO);
    }

    static String[] campi(String riga) {
        return riga.split("\\s*;\\s*");
    }

    static Optional<Integer> intero(String testo) {
        try {
            return Optional.of(Integer.parseInt(testo.trim()));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
