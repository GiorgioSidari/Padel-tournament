package torneopadel.console;

import torneopadel.modello.Spareggio;
import torneopadel.modello.SpareggioGiocato;

import java.io.PrintStream;
import java.util.List;

/** Stampa gli accoppiamenti e i risultati degli spareggi. */
public final class StampaSpareggi {

    private final PrintStream out;

    public StampaSpareggi(PrintStream out) {
        this.out = out;
    }

    public void accoppiamenti(List<Spareggio> spareggi) {
        out.println();
        Riquadro.stampa(out, "SPAREGGI 2a vs 3a (art.9)");
        out.println("\n  Accoppiamenti:");
        for (int i = 0; i < spareggi.size(); i++) {
            Spareggio spareggio = spareggi.get(i);
            out.printf("    Sp.%d:  %-30s (%da sec.)   vs   %-30s (%da terza)%n",
                    i + 1, spareggio.seconda().nome(), i + 1,
                    spareggio.terza().nome(), spareggi.size() - i);
        }
    }

    public void risultati(List<SpareggioGiocato> giocati) {
        out.println("\n  Risultati:");
        for (int i = 0; i < giocati.size(); i++) {
            SpareggioGiocato giocato = giocati.get(i);
            out.printf("    Sp.%d:  %-28s vs %-28s  =>  %s%n", i + 1,
                    giocato.spareggio().seconda().nome(),
                    giocato.spareggio().terza().nome(),
                    giocato.vincente().nome());
        }
    }
}
