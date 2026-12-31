package torneopadel.console;

import org.junit.jupiter.api.Test;
import torneopadel.modello.Partita;
import torneopadel.modello.Squadra;
import torneopadel.modello.Tabellone;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StampaTabelloneTest {

    private static final int RIGHE_RIQUADRO = 5;

    @Test
    void iBordiDeiRiquadriSonoAllineati() {
        Partita partita = new Partita(
                new Squadra("Abc", 1, 0, 0, 0),
                new Squadra("Una squadra dal nome davvero troppo lungo", 8, 0, 0, 0));
        List<String> righe = stampa(
                new Tabellone("GOLD", 10, Collections.nCopies(8, partita)));

        int riquadri = 0;
        for (int i = 0; i < righe.size(); i++) {
            if (righe.get(i).endsWith("┐")) {
                riquadri++;
                assertEquals(1, righe.subList(i, i + RIGHE_RIQUADRO).stream()
                        .mapToInt(String::length).distinct().count());
            }
        }
        assertEquals(8, riquadri);
    }

    private static List<String> stampa(Tabellone tabellone) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new StampaTabellone(new PrintStream(output, true, StandardCharsets.UTF_8))
                .stampa(tabellone);
        return output.toString(StandardCharsets.UTF_8).lines().toList();
    }
}
