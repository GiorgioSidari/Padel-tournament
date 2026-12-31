package torneopadel.tabellone;

import org.junit.jupiter.api.Test;
import torneopadel.modello.EsitoSpareggio;
import torneopadel.modello.Partita;
import torneopadel.modello.Spareggio;
import torneopadel.modello.SpareggioGiocato;
import torneopadel.modello.Squadra;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeneratoreTabelloniTest {

    private static final List<Squadra> PRIME = squadre("P");
    private static final List<Squadra> SECONDE = squadre("S");
    private static final List<Squadra> TERZE = squadre("T");
    private static final List<Squadra> QUARTE = squadre("Q");

    @Test
    void laMiglioreSecondaAffrontaLaPeggioreTerza() {
        assertEquals(List.of(
                        new Spareggio(SECONDE.get(0), TERZE.get(1)),
                        new Spareggio(SECONDE.get(1), TERZE.get(0))),
                GeneratoreSpareggi.accoppia(SECONDE, TERZE));
    }

    @Test
    void nelGoldLaMigliorePrimaAffrontaLaVincenteDellUltimoSpareggio() {
        assertEquals(List.of(
                        new Partita(PRIME.get(0), TERZE.get(0)),
                        new Partita(PRIME.get(1), SECONDE.get(0))),
                GeneratoreTabelloni.gold(PRIME, spareggiGiocati()).ottavi());
    }

    @Test
    void nelSilverLaMiglioreQuartaAffrontaLaPerdenteDelPrimoSpareggio() {
        assertEquals(List.of(
                        new Partita(QUARTE.get(0), TERZE.get(1)),
                        new Partita(QUARTE.get(1), SECONDE.get(1))),
                GeneratoreTabelloni.silver(QUARTE, spareggiGiocati()).ottavi());
    }

    /** Spareggio 1: S1 batte T2. Spareggio 2: T1 batte S2. */
    private static List<SpareggioGiocato> spareggiGiocati() {
        return GeneratoreSpareggi.applicaEsiti(
                GeneratoreSpareggi.accoppia(SECONDE, TERZE),
                List.of(EsitoSpareggio.VINCE_SECONDA, EsitoSpareggio.VINCE_TERZA));
    }

    private static List<Squadra> squadre(String prefisso) {
        return IntStream.rangeClosed(1, 2)
                .mapToObj(i -> new Squadra(prefisso + i, i, 0, 0, 0))
                .toList();
    }
}
