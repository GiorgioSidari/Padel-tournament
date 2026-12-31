package padeltournament.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayoffOutcomeTest {

    @Test
    void recognizesValidCodes() {
        assertEquals(Optional.of(PlayoffOutcome.SECOND_WINS), PlayoffOutcome.fromCode(1));
        assertEquals(Optional.of(PlayoffOutcome.THIRD_WINS), PlayoffOutcome.fromCode(2));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 3})
    void rejectsOtherCodes(int code) {
        assertEquals(Optional.empty(), PlayoffOutcome.fromCode(code));
    }
}
