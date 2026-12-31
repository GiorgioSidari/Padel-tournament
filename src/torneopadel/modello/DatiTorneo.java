package torneopadel.modello;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Contenuto del file del torneo. */
public final class DatiTorneo {

    private final List<Girone> gironi;
    private final List<EsitoSpareggio> esitiSpareggi;
    private final Map<String, Integer> risposteTieBreak;

    /**
     * @param esitiSpareggi    lista vuota se gli spareggi non sono ancora stati giocati
     * @param risposteTieBreak risposte già date, nell'ordine in cui compaiono nel file
     */
    public DatiTorneo(List<Girone> gironi, List<EsitoSpareggio> esitiSpareggi,
                      Map<String, Integer> risposteTieBreak) {
        this.gironi = List.copyOf(gironi);
        this.esitiSpareggi = List.copyOf(esitiSpareggi);
        this.risposteTieBreak = risposteTieBreak;
    }

    public List<Girone> gironi() {
        return gironi;
    }

    /** Gli esiti degli spareggi, assenti se non ancora inseriti nel file. */
    public Optional<List<EsitoSpareggio>> esitiSpareggi() {
        return Optional.of(esitiSpareggi).filter(esiti -> !esiti.isEmpty());
    }

    public Map<String, Integer> risposteTieBreak() {
        return risposteTieBreak;
    }
}
