package torneopadel.classifica;

import org.junit.jupiter.api.Test;
import torneopadel.modello.Fascia;
import torneopadel.modello.Girone;
import torneopadel.modello.Squadra;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassificaGeneraleTest {

    @Test
    void ordinaPerVittorieSetGameEInfineGirone() {
        Squadra a = new Squadra("A", 1, 2, 1, 1);
        Squadra b = new Squadra("B", 2, 2, 1, 1);
        Squadra c = new Squadra("C", 3, 2, 1, 5);
        Squadra d = new Squadra("D", 4, 2, 3, 0);
        Squadra e = new Squadra("E", 5, 3, -1, -1);

        assertEquals(List.of(e, d, c, a, b), classifica(a, b, c, d, e).fascia(Fascia.PRIME));
    }

    @Test
    void ignoraIGironiSenzaSquadreNellaFascia() {
        assertEquals(List.of(),
                classifica(new Squadra("A", 1, 0, 0, 0)).fascia(Fascia.SECONDE));
    }

    private static ClassificaGenerale classifica(Squadra... prime) {
        return new ClassificaGenerale(List.of(prime).stream()
                .map(prima -> new Girone(prima.girone(), List.of(prima)))
                .toList());
    }
}
