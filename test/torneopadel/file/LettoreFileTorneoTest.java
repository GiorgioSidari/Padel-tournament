package torneopadel.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import torneopadel.TorneoException;
import torneopadel.modello.DatiTorneo;
import torneopadel.modello.EsitoSpareggio;
import torneopadel.modello.Squadra;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LettoreFileTorneoTest {

    @TempDir
    private Path cartella;

    @Test
    void leggeTutteLeSezioni() throws IOException {
        DatiTorneo dati = leggi("""
                # commento
                GIRONE 2
                Però & C. ; 9 ; +6 ; -23
                <squadra> ; <v> ; <set> ; <game>

                SPAREGGI
                1 2 1 1 1 1 1 1
                TIEBREAK
                G1_SD_A_vs_B ; 2
                """);

        assertEquals(8, dati.gironi().size());
        assertEquals(List.of(new Squadra("Però & C.", 2, 9, 6, -23)),
                dati.gironi().get(1).squadre());
        assertEquals(Optional.of(EsitoSpareggio.VINCE_TERZA),
                dati.esitiSpareggi().map(esiti -> esiti.get(1)));
        assertEquals(Map.of("G1_SD_A_vs_B", 2), dati.risposteTieBreak());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "SPAREGGI\n", "SPAREGGI\n1 2 1", "SPAREGGI\n<1 o 2> ; <1 o 2>",
            "SPAREGGI\n? 1 1 1 1 1 1 1"})
    void gliEsitiIncompletiSonoAssenti(String contenuto) throws IOException {
        assertEquals(Optional.empty(), leggi(contenuto).esitiSpareggi());
    }

    @ParameterizedTest
    @ValueSource(strings = {"GIRONE 0", "GIRONE 9", "GIRONE 1\nA ; tre ; 0 ; 0",
            "SPAREGGI\n1 1 1 1 1 1 1 3"})
    void segnalaIDatiNonValidi(String contenuto) {
        assertThrows(TorneoException.class, () -> leggi(contenuto));
    }

    private DatiTorneo leggi(String contenuto) throws IOException {
        return LettoreFileTorneo.leggi(Files.writeString(cartella.resolve("torneo.txt"), contenuto));
    }
}
