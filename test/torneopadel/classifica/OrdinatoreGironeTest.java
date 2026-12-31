package torneopadel.classifica;

import org.junit.jupiter.api.Test;
import torneopadel.modello.Girone;
import torneopadel.modello.Squadra;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrdinatoreGironeTest {

    private static final Set<String> CICLO = Set.of("A>B", "B>C", "C>A");

    @Test
    void senzaParitaContanoSoloLeVittorie() {
        assertEquals(List.of("B", "A"), ordina(new ArbitroFinto(Set.of(), List.of()),
                squadra("A", 1, 9, 9), squadra("B", 2, -9, -9)));
    }

    @Test
    void loScontroDirettoPrevaleSulleDifferenze() {
        assertEquals(List.of("B", "A"), ordina(new ArbitroFinto(Set.of("B>A"), List.of()),
                squadra("A", 2, 5, 5), squadra("B", 2, 0, 0)));
    }

    @Test
    void traTreSquadreContaIlNumeroDiScontriVinti() {
        assertEquals(List.of("C", "B", "A"),
                ordina(new ArbitroFinto(Set.of("C>A", "C>B", "B>A"), List.of()),
                        squadra("A", 2, 0, 0), squadra("B", 2, 0, 0), squadra("C", 2, 0, 0)));
    }

    @Test
    void ilCicloSiRisolveConLaDifferenzaSetEPoiGame() {
        assertEquals(List.of("C", "B", "A"), ordina(new ArbitroFinto(CICLO, List.of()),
                squadra("A", 2, 1, 3), squadra("B", 2, 1, 4), squadra("C", 2, 2, 0)));
    }

    @Test
    void laParitaTotaleSiRisolveConUnaMonetinaPerPosizione() {
        ArbitroFinto arbitro = new ArbitroFinto(CICLO, List.of("B", "C"));

        assertEquals(List.of("B", "C", "A"), ordina(arbitro,
                squadra("A", 2, 0, 0), squadra("B", 2, 0, 0), squadra("C", 2, 0, 0)));
        assertTrue(arbitro.monetineEsaurite());
    }

    private static List<String> ordina(ArbitroFinto arbitro, Squadra... squadre) {
        Girone ordinato = new OrdinatoreGirone(arbitro).ordina(new Girone(1, List.of(squadre)));
        return ordinato.squadre().stream().map(Squadra::nome).toList();
    }

    private static Squadra squadra(String nome, int vittorie, int diffSet, int diffGame) {
        return new Squadra(nome, 1, vittorie, diffSet, diffGame);
    }
}
