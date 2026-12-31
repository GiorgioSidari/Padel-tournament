package torneopadel.console;

import org.junit.jupiter.api.Test;
import torneopadel.TorneoException;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LettoreConsoleTest {

    @Test
    void ripeteLaRichiestaFinoAUnValoreValido() {
        assertEquals(2, lettore("x\n\n0\n3\n 2 \n1\n").leggiIntero(1, 2));
    }

    @Test
    void segnalaLInputTerminato() {
        assertThrows(TorneoException.class, () -> lettore("x\n").leggiIntero(1, 2));
    }

    private static LettoreConsole lettore(String input) {
        return new LettoreConsole(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(OutputStream.nullOutputStream()));
    }
}
