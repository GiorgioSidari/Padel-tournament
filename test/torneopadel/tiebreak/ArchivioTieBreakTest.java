package torneopadel.tiebreak;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArchivioTieBreakTest {

    @Test
    void trovaSoloLeRisposteValide() {
        ArchivioTieBreak archivio = new ArchivioTieBreak(Map.of("ok", 2, "alta", 3, "zero", 0));

        assertEquals(Optional.of(2), archivio.cerca("ok", 2));
        assertEquals(Optional.empty(), archivio.cerca("alta", 2));
        assertEquals(Optional.empty(), archivio.cerca("zero", 2));
        assertEquals(Optional.empty(), archivio.cerca("assente", 2));
    }

    @Test
    void leNuoveRisposteSostituisconoQuelleSalvate() {
        ArchivioTieBreak archivio = new ArchivioTieBreak(Map.of("a", 9, "b", 1));
        assertFalse(archivio.haNuoveRisposte());

        archivio.registra("a", 1);

        assertTrue(archivio.haNuoveRisposte());
        assertEquals(Map.of("a", 1, "b", 1), archivio.tutte());
    }
}
