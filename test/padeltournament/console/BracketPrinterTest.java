package padeltournament.console;

import org.junit.jupiter.api.Test;
import padeltournament.model.Bracket;
import padeltournament.model.Match;
import padeltournament.model.Team;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BracketPrinterTest {

    private static final int BOX_LINES = 5;

    @Test
    void boxBordersAreAligned() {
        Match match = new Match(
                new Team("Abc", 1, 0, 0, 0),
                new Team("A team whose name is really far too long", 8, 0, 0, 0));
        List<String> lines = print(
                new Bracket("GOLD", 10, Collections.nCopies(8, match)));

        int boxes = 0;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).endsWith("┐")) {
                boxes++;
                assertEquals(1, lines.subList(i, i + BOX_LINES).stream()
                        .mapToInt(String::length).distinct().count());
            }
        }
        assertEquals(8, boxes);
    }

    private static List<String> print(Bracket bracket) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new BracketPrinter(new PrintStream(output, true, StandardCharsets.UTF_8))
                .print(bracket);
        return output.toString(StandardCharsets.UTF_8).lines().toList();
    }
}
