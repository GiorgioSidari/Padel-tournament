package torneopadel.file;

import java.util.Arrays;
import java.util.Optional;
import java.util.regex.Pattern;

/** Sezioni del file del torneo, riconosciute dalla riga di intestazione. */
enum SezioneFile {
    GIRONE("GIRONE \\d+"),
    SPAREGGI("SPAREGGI"),
    TIEBREAK("TIEBREAK");

    private final Pattern intestazione;

    SezioneFile(String intestazione) {
        this.intestazione = Pattern.compile(intestazione);
    }

    /** La sezione aperta dalla riga, se la riga è un'intestazione. */
    static Optional<SezioneFile> daIntestazione(String riga) {
        return Arrays.stream(values())
                .filter(sezione -> sezione.intestazione.matcher(riga.trim()).matches())
                .findFirst();
    }
}
