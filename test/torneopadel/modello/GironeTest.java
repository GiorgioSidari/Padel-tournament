package torneopadel.modello;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GironeTest {

    private static final Squadra A = new Squadra("A", 1, 3, 0, 0);
    private static final Squadra B = new Squadra("B", 1, 2, 0, 0);

    @Test
    void restituisceLaClassificataDellaFascia() {
        assertEquals(Optional.of(B), new Girone(1, List.of(A, B)).classificata(Fascia.SECONDE));
    }

    @Test
    void laClassificataEAssenteSeMancanoSquadre() {
        assertEquals(Optional.empty(), new Girone(1, List.of(A, B)).classificata(Fascia.TERZE));
    }

    @Test
    void eCompletoConQuattroSquadre() {
        assertFalse(new Girone(1, List.of(A, B, A)).completo());
        assertTrue(new Girone(1, List.of(A, B, A, B)).completo());
    }
}
