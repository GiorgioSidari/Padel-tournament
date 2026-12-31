package torneopadel.tabellone;

import torneopadel.modello.EsitoSpareggio;
import torneopadel.modello.Spareggio;
import torneopadel.modello.SpareggioGiocato;
import torneopadel.modello.Squadra;

import java.util.List;
import java.util.stream.IntStream;

/** Spareggi tra seconde e terze classificate (art. 9). */
public final class GeneratoreSpareggi {

    private GeneratoreSpareggi() {
    }

    /** Accoppia la migliore seconda con la peggiore terza, e così via. */
    public static List<Spareggio> accoppia(List<Squadra> seconde, List<Squadra> terze) {
        int ultimo = terze.size() - 1;
        return IntStream.range(0, seconde.size())
                .mapToObj(i -> new Spareggio(seconde.get(i), terze.get(ultimo - i)))
                .toList();
    }

    public static List<SpareggioGiocato> applicaEsiti(List<Spareggio> spareggi,
                                                       List<EsitoSpareggio> esiti) {
        return IntStream.range(0, spareggi.size())
                .mapToObj(i -> new SpareggioGiocato(spareggi.get(i), esiti.get(i)))
                .toList();
    }
}
