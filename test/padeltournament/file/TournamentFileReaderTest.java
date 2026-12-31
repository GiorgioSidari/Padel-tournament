package padeltournament.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import padeltournament.TournamentException;
import padeltournament.model.PlayoffOutcome;
import padeltournament.model.Team;
import padeltournament.model.TournamentData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TournamentFileReaderTest {

    @TempDir
    private Path folder;

    @Test
    void readsAllSections() throws IOException {
        TournamentData data = read("""
                # comment
                GROUP 2
                Café & Co. ; 9 ; +6 ; -23
                <team> ; <w> ; <set> ; <game>

                PLAYOFFS
                1 2 1 1 1 1 1 1
                TIEBREAK
                G1_SD_A_vs_B ; 2
                """);

        assertEquals(8, data.groups().size());
        assertEquals(List.of(new Team("Café & Co.", 2, 9, 6, -23)),
                data.groups().get(1).teams());
        assertEquals(Optional.of(PlayoffOutcome.THIRD_WINS),
                data.playoffOutcomes().map(outcomes -> outcomes.get(1)));
        assertEquals(Map.of("G1_SD_A_vs_B", 2), data.tieBreakAnswers());
    }

    @Test
    void acceptsItalianHeaders() throws IOException {
        TournamentData data = read("GIRONE 1\nA ; 1 ; 0 ; 0\nSPAREGGI\n1 1 1 1 1 1 1 2\n");

        assertEquals(1, data.groups().get(0).teams().size());
        assertEquals(Optional.of(8), data.playoffOutcomes().map(List::size));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "PLAYOFFS\n", "PLAYOFFS\n1 2 1", "PLAYOFFS\n<1 or 2> ; <1 or 2>",
            "PLAYOFFS\n? 1 1 1 1 1 1 1"})
    void incompleteOutcomesAreAbsent(String content) throws IOException {
        assertEquals(Optional.empty(), read(content).playoffOutcomes());
    }

    @ParameterizedTest
    @ValueSource(strings = {"GROUP 0", "GROUP 9", "GROUP 1\nA ; three ; 0 ; 0",
            "PLAYOFFS\n1 1 1 1 1 1 1 3"})
    void reportsInvalidData(String content) {
        assertThrows(TournamentException.class, () -> read(content));
    }

    private TournamentData read(String content) throws IOException {
        return TournamentFileReader.read(Files.writeString(folder.resolve("tournament.txt"), content));
    }
}
