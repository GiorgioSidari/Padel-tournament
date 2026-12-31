package torneopadel.classifica;

import torneopadel.modello.Fascia;
import torneopadel.modello.Girone;
import torneopadel.modello.Squadra;

import java.util.List;
import java.util.Optional;

/** Classifiche trasversali ai gironi, una per ogni fascia di piazzamento (art. 8). */
public final class ClassificaGenerale {

    private final List<Girone> gironiOrdinati;

    public ClassificaGenerale(List<Girone> gironiOrdinati) {
        this.gironiOrdinati = List.copyOf(gironiOrdinati);
    }

    /** Le squadre della fascia, dalla migliore; a parità totale vale l'ordine dei gironi. */
    public List<Squadra> fascia(Fascia fascia) {
        return gironiOrdinati.stream()
                .map(girone -> girone.classificata(fascia))
                .flatMap(Optional::stream)
                .sorted(CriteriOrdinamento.VITTORIE_E_DIFFERENZE)
                .toList();
    }
}
