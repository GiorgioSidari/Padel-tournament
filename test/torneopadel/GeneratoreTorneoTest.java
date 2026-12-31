package torneopadel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Esegue l'intero programma su un torneo con parità risolte da scontri diretti e monetine. */
class GeneratoreTorneoTest {

    private static final String RISPOSTE = "1 1 1 2 1 2 2 1 1 2 1 1 1 1 1 1 1 1 1 1".replace(' ', '\n');

    @TempDir
    private Path cartella;
    private Path file;

    @BeforeEach
    void preparaFile() throws IOException {
        file = Files.writeString(cartella.resolve("torneo.txt"), risorsa("torneo.txt"));
    }

    /**
     * L'output atteso è stato prodotto dalla versione del programma precedente al refactoring,
     * correggendo poi solo la larghezza dei riquadri nell'albero degli ottavi.
     */
    @Test
    void produceLOutputAtteso() throws IOException {
        assertEquals(risorsa("output_atteso.txt"), esegui(RISPOSTE));
    }

    @Test
    void alSecondoLancioNonChiedeNulla() throws IOException {
        esegui(RISPOSTE);
        String contenutoSalvato = Files.readString(file);

        String output = esegui("");

        assertFalse(output.contains("Inserisci"));
        assertTrue(output.contains("TABELLONE SILVER"));
        assertEquals(contenutoSalvato, Files.readString(file));
    }

    @Test
    void siFermaSeMancanoGironi() throws IOException {
        Files.writeString(file, "GIRONE 1\nA ; 1 ; 0 ; 0\n");

        String output = esegui("");

        assertTrue(output.contains("Mancano dati per alcuni gironi"));
        assertFalse(output.contains("Accoppiamenti"));
    }

    @Test
    void siFermaSeMancanoGliSpareggi() throws IOException {
        Files.writeString(file, risorsa("torneo.txt").replaceAll("(?s)SPAREGGI.*", ""));

        String output = esegui(RISPOSTE);

        assertTrue(output.contains("Risultati spareggi non inseriti"));
        assertFalse(output.contains("TABELLONE"));
    }

    private String esegui(String input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new GeneratoreTorneo(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(output, true, StandardCharsets.UTF_8)).esegui(file);
        return output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static String risorsa(String nome) throws IOException {
        try (InputStream in = GeneratoreTorneoTest.class.getResourceAsStream(nome)) {
            return new String(Objects.requireNonNull(in, nome).readAllBytes(),
                    StandardCharsets.UTF_8).replace("\r\n", "\n");
        }
    }
}
