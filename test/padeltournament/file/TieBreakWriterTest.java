package padeltournament.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TieBreakWriterTest {

    @TempDir
    private Path folder;

    @Test
    void appendsTheSectionAtTheEnd() throws IOException {
        assertEquals(List.of("GROUP 1", "", "TIEBREAK", "k ; 2"),
                save(List.of("GROUP 1"), Map.of("k", 2)));
    }

    @Test
    void replacesTheSectionKeepingFollowingCommentsAndPlayoffs() throws IOException {
        List<String> original = List.of(
                "GROUP 1", "TIEBREAK", "old ; 1", "# note", "PLAYOFFS", "1 1 1 1 1 1 1 2");

        assertEquals(List.of("GROUP 1", "# note", "PLAYOFFS", "1 1 1 1 1 1 1 2",
                        "", "TIEBREAK", "new ; 1"),
                save(original, Map.of("new", 1)));
    }

    private List<String> save(List<String> lines, Map<String, Integer> answers)
            throws IOException {
        Path file = Files.write(folder.resolve("tournament.txt"), lines);
        TieBreakWriter.save(file, answers);
        return Files.readAllLines(file);
    }
}
