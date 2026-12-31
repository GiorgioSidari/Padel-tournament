package torneopadel.classifica;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GruppiParitaTest {

    @Test
    void raggruppaIPariMeritoMantenendoLOrdineDiPartenza() {
        List<List<String>> gruppi = GruppiParita.ordinaERaggruppa(
                List.of("ccc", "b", "aaa", "zz"), Comparator.comparingInt(String::length));

        assertEquals(List.of(List.of("b"), List.of("zz"), List.of("ccc", "aaa")), gruppi);
    }

    @Test
    void unaListaVuotaNonHaGruppi() {
        assertEquals(List.of(),
                GruppiParita.ordinaERaggruppa(List.<String>of(), Comparator.naturalOrder()));
    }
}
