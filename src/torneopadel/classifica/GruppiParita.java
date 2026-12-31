package torneopadel.classifica;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Ordina una lista e la suddivide in gruppi di elementi a pari merito. */
final class GruppiParita {

    private GruppiParita() {
    }

    /** L'ordinamento è stabile: a pari merito resta l'ordine di partenza. */
    static <T> List<List<T>> ordinaERaggruppa(List<T> elementi, Comparator<? super T> criterio) {
        List<List<T>> gruppi = new ArrayList<>();
        for (T elemento : elementi.stream().sorted(criterio).toList()) {
            if (gruppi.isEmpty() || criterio.compare(ultimoGruppo(gruppi).get(0), elemento) != 0) {
                gruppi.add(new ArrayList<>());
            }
            ultimoGruppo(gruppi).add(elemento);
        }
        return gruppi;
    }

    private static <T> List<T> ultimoGruppo(List<List<T>> gruppi) {
        return gruppi.get(gruppi.size() - 1);
    }
}
