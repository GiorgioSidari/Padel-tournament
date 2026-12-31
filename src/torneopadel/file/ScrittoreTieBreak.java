package torneopadel.file;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Salva le risposte ai tie-break nel file del torneo, lasciando intatte le altre sezioni. */
public final class ScrittoreTieBreak {

    private ScrittoreTieBreak() {
    }

    public static void salva(Path file, Map<String, Integer> risposte) throws IOException {
        List<String> righe = senzaTieBreak(FileTesto.leggiRighe(file));
        righe.add("");
        righe.add(SezioneFile.TIEBREAK.name());
        risposte.forEach((chiave, risposta) ->
                righe.add(chiave + FormatoFile.SEPARATORE + risposta));
        FileTesto.scriviRighe(file, righe);
    }

    /** Rimuove la sezione TIEBREAK, conservando i commenti e le sezioni che la seguono. */
    private static List<String> senzaTieBreak(List<String> righe) {
        List<String> conservate = new ArrayList<>();
        boolean inTieBreak = false;
        for (String riga : righe) {
            Optional<SezioneFile> sezione = SezioneFile.daIntestazione(riga);
            if (sezione.isPresent()) {
                inTieBreak = sezione.get() == SezioneFile.TIEBREAK;
            }
            if (!inTieBreak || FormatoFile.commento(riga)) {
                conservate.add(riga);
            }
        }
        return conservate;
    }
}
