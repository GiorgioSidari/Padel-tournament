package padeltournament.console;

import org.junit.jupiter.api.Test;
import padeltournament.TournamentException;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConsoleReaderTest {

    @Test
    void repeatsThePromptUntilTheValueIsValid() {
        assertEquals(2, reader("x\n\n0\n3\n 2 \n1\n").readInt(1, 2));
    }

    @Test
    void reportsEndOfInput() {
        assertThrows(TournamentException.class, () -> reader("x\n").readInt(1, 2));
    }

    private static ConsoleReader reader(String input) {
        return new ConsoleReader(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(OutputStream.nullOutputStream()));
    }
}
