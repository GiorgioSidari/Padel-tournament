package padeltournament;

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

/** Runs the whole program on a tournament with ties settled by head-to-heads and coin tosses. */
class TournamentRunnerTest {

    private static final String ANSWERS = "1 1 1 2 1 2 2 1 1 2 1 1 1 1 1 1 1 1 1 1".replace(' ', '\n');

    @TempDir
    private Path folder;
    private Path file;

    @BeforeEach
    void prepareFile() throws IOException {
        file = Files.writeString(folder.resolve("tournament.txt"), resource("tournament.txt"));
    }

    /**
     * The expected output comes from the version that preceded the refactoring; only the
     * box widths in the round-of-16 tree and the language were changed afterwards.
     */
    @Test
    void producesTheExpectedOutput() throws IOException {
        assertEquals(resource("expected_output.txt"), run(ANSWERS));
    }

    @Test
    void asksNothingOnTheSecondRun() throws IOException {
        run(ANSWERS);
        String savedContent = Files.readString(file);

        String output = run("");

        assertFalse(output.contains("Enter"));
        assertTrue(output.contains("SILVER BRACKET"));
        assertEquals(savedContent, Files.readString(file));
    }

    @Test
    void stopsWhenGroupsAreMissing() throws IOException {
        Files.writeString(file, "GROUP 1\nA ; 1 ; 0 ; 0\n");

        String output = run("");

        assertTrue(output.contains("Some groups are missing data"));
        assertFalse(output.contains("Matchups"));
    }

    @Test
    void stopsWhenPlayoffsAreMissing() throws IOException {
        Files.writeString(file, resource("tournament.txt").replaceAll("(?s)PLAYOFFS.*", ""));

        String output = run(ANSWERS);

        assertTrue(output.contains("Playoff results not entered"));
        assertFalse(output.contains("BRACKET"));
    }

    private String run(String input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new TournamentRunner(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(output, true, StandardCharsets.UTF_8)).run(file);
        return output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static String resource(String name) throws IOException {
        try (InputStream in = TournamentRunnerTest.class.getResourceAsStream(name)) {
            return new String(Objects.requireNonNull(in, name).readAllBytes(),
                    StandardCharsets.UTF_8).replace("\r\n", "\n");
        }
    }
}
