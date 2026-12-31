package torneopadel.tiebreak;

import org.junit.jupiter.api.Test;
import torneopadel.modello.Squadra;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Il formato delle chiavi non deve cambiare: è quello dei file già salvati. */
class ChiaviTieBreakTest {

    private static final Squadra TIKKIO = new Squadra("Los tikkio's", 8, 0, 0, 0);
    private static final Squadra PEACH = new Squadra("Peach & Daisy", 8, 0, 0, 0);

    @Test
    void chiaveScontroDiretto() {
        assertEquals("G8_SD_Los_tikkio_s_vs_Peach___Daisy",
                ChiaviTieBreak.scontroDiretto(8, TIKKIO, PEACH));
    }

    @Test
    void chiaveMonetina() {
        assertEquals("G8_MON_2_Los_tikkio_s_Peach___Daisy",
                ChiaviTieBreak.monetina(8, 2, List.of(TIKKIO, PEACH)));
    }
}
