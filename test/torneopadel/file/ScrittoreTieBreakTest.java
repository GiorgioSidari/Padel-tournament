package torneopadel.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScrittoreTieBreakTest {

    @TempDir
    private Path cartella;

    @Test
    void aggiungeLaSezioneInFondo() throws IOException {
        assertEquals(List.of("GIRONE 1", "", "TIEBREAK", "k ; 2"),
                salva(List.of("GIRONE 1"), Map.of("k", 2)));
    }

    @Test
    void sostituisceLaSezioneConservandoCommentiESpareggiSuccessivi() throws IOException {
        List<String> originale = List.of(
                "GIRONE 1", "TIEBREAK", "vecchia ; 1", "# nota", "SPAREGGI", "1 1 1 1 1 1 1 2");

        assertEquals(List.of("GIRONE 1", "# nota", "SPAREGGI", "1 1 1 1 1 1 1 2",
                        "", "TIEBREAK", "nuova ; 1"),
                salva(originale, Map.of("nuova", 1)));
    }

    private List<String> salva(List<String> righe, Map<String, Integer> risposte)
            throws IOException {
        Path file = Files.write(cartella.resolve("torneo.txt"), righe);
        ScrittoreTieBreak.salva(file, risposte);
        return Files.readAllLines(file);
    }
}
