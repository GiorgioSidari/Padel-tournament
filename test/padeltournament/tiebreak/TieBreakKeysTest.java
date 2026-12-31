package padeltournament.tiebreak;

import org.junit.jupiter.api.Test;
import padeltournament.model.Team;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The key format must not change: existing saved files rely on it. */
class TieBreakKeysTest {

    private static final Team TIKKIO = new Team("Los tikkio's", 8, 0, 0, 0);
    private static final Team PEACH = new Team("Peach & Daisy", 8, 0, 0, 0);

    @Test
    void headToHeadKey() {
        assertEquals("G8_SD_Los_tikkio_s_vs_Peach___Daisy",
                TieBreakKeys.headToHead(8, TIKKIO, PEACH));
    }

    @Test
    void coinTossKey() {
        assertEquals("G8_MON_2_Los_tikkio_s_Peach___Daisy",
                TieBreakKeys.coinToss(8, 2, List.of(TIKKIO, PEACH)));
    }
}
