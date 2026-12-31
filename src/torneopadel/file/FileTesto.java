package torneopadel.file;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Lettura e scrittura di file di testo UTF-8. */
final class FileTesto {

    private FileTesto() {
    }

    /** A differenza di {@link Files#readAllLines}, tollera eventuali byte non validi in UTF-8. */
    static List<String> leggiRighe(Path file) throws IOException {
        return new String(Files.readAllBytes(file), StandardCharsets.UTF_8).lines().toList();
    }

    static void scriviRighe(Path file, List<String> righe) throws IOException {
        Files.write(file, righe, StandardCharsets.UTF_8);
    }
}
