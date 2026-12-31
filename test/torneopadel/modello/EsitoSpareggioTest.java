package torneopadel.modello;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EsitoSpareggioTest {

    @Test
    void riconosceICodiciValidi() {
        assertEquals(Optional.of(EsitoSpareggio.VINCE_SECONDA), EsitoSpareggio.daCodice(1));
        assertEquals(Optional.of(EsitoSpareggio.VINCE_TERZA), EsitoSpareggio.daCodice(2));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 3})
    void rifiutaGliAltriCodici(int codice) {
        assertEquals(Optional.empty(), EsitoSpareggio.daCodice(codice));
    }
}
