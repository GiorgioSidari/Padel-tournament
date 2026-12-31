package torneopadel.tabellone;

import torneopadel.modello.Partita;
import torneopadel.modello.SpareggioGiocato;
import torneopadel.modello.Squadra;
import torneopadel.modello.Tabellone;

import java.util.List;
import java.util.stream.IntStream;

/** Ottavi di finale dei tabelloni GOLD e SILVER. */
public final class GeneratoreTabelloni {

    private GeneratoreTabelloni() {
    }

    /** Art. 10: la prima n. 1 affronta la vincente dell'ultimo spareggio, e così via. */
    public static Tabellone gold(List<Squadra> prime, List<SpareggioGiocato> spareggi) {
        int ultimo = spareggi.size() - 1;
        List<Partita> ottavi = IntStream.range(0, prime.size())
                .mapToObj(i -> new Partita(prime.get(i), spareggi.get(ultimo - i).vincente()))
                .toList();
        return new Tabellone("GOLD", 10, ottavi);
    }

    /** Art. 11: la quarta n. 1 affronta la perdente del primo spareggio, e così via. */
    public static Tabellone silver(List<Squadra> quarte, List<SpareggioGiocato> spareggi) {
        List<Partita> ottavi = IntStream.range(0, quarte.size())
                .mapToObj(i -> new Partita(quarte.get(i), spareggi.get(i).perdente()))
                .toList();
        return new Tabellone("SILVER", 11, ottavi);
    }
}
