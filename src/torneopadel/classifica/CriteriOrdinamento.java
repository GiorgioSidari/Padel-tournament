package torneopadel.classifica;

import torneopadel.modello.Squadra;

import java.util.Comparator;

/** Criteri numerici di ordinamento delle squadre, dalla migliore alla peggiore. */
final class CriteriOrdinamento {

    static final Comparator<Squadra> VITTORIE =
            Comparator.comparingInt(Squadra::vittorie).reversed();

    static final Comparator<Squadra> DIFFERENZE =
            Comparator.comparingInt(Squadra::diffSet)
                    .thenComparingInt(Squadra::diffGame)
                    .reversed();

    static final Comparator<Squadra> VITTORIE_E_DIFFERENZE = VITTORIE.thenComparing(DIFFERENZE);

    private CriteriOrdinamento() {
    }
}
