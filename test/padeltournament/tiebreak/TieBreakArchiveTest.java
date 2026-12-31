package padeltournament.tiebreak;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TieBreakArchiveTest {

    @Test
    void findsOnlyValidAnswers() {
        TieBreakArchive archive = new TieBreakArchive(Map.of("ok", 2, "high", 3, "zero", 0));

        assertEquals(Optional.of(2), archive.find("ok", 2));
        assertEquals(Optional.empty(), archive.find("high", 2));
        assertEquals(Optional.empty(), archive.find("zero", 2));
        assertEquals(Optional.empty(), archive.find("missing", 2));
    }

    @Test
    void newAnswersReplaceSavedOnes() {
        TieBreakArchive archive = new TieBreakArchive(Map.of("a", 9, "b", 1));
        assertFalse(archive.hasNewAnswers());

        archive.add("a", 1);

        assertTrue(archive.hasNewAnswers());
        assertEquals(Map.of("a", 1, "b", 1), archive.all());
    }
}
