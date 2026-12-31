package torneopadel.tiebreak;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Risposte ai tie-break: quelle già salvate nel file e quelle date in questa esecuzione. */
public final class ArchivioTieBreak {

    private final Map<String, Integer> salvate;
    private final Map<String, Integer> nuove = new LinkedHashMap<>();

    public ArchivioTieBreak(Map<String, Integer> salvate) {
        this.salvate = new LinkedHashMap<>(salvate);
    }

    /** La risposta salvata per la chiave, se esiste ed è compresa tra 1 e {@code massimo}. */
    public Optional<Integer> cerca(String chiave, int massimo) {
        return Optional.ofNullable(salvate.get(chiave))
                .filter(risposta -> risposta >= 1 && risposta <= massimo);
    }

    public void registra(String chiave, int risposta) {
        nuove.put(chiave, risposta);
    }

    public boolean haNuoveRisposte() {
        return !nuove.isEmpty();
    }

    public Map<String, Integer> tutte() {
        Map<String, Integer> unione = new LinkedHashMap<>(salvate);
        unione.putAll(nuove);
        return unione;
    }
}
