package torneopadel.modello;

import java.util.List;
import java.util.Optional;

/** Un girone; una volta ordinato, le squadre sono in ordine di classifica. */
public record Girone(int numero, List<Squadra> squadre) {

    public Girone {
        squadre = List.copyOf(squadre);
    }

    public boolean vuoto() {
        return squadre.isEmpty();
    }

    public boolean completo() {
        return squadre.size() >= RegoleTorneo.SQUADRE_PER_GIRONE;
    }

    /** La squadra classificata nella fascia indicata, se il girone ne ha abbastanza. */
    public Optional<Squadra> classificata(Fascia fascia) {
        return squadre.stream().skip(fascia.indice()).findFirst();
    }
}
