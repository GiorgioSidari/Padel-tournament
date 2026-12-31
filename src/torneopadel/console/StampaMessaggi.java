package torneopadel.console;

import java.io.PrintStream;

/** Titoli e avvisi generali del programma. */
public final class StampaMessaggi {

    private final PrintStream out;

    public StampaMessaggi(PrintStream out) {
        this.out = out;
    }

    public void titolo(String testo) {
        Riquadro.stampa(out, testo);
        out.println();
    }

    public void tieBreakSalvati() {
        out.println();
        out.println("  [Le risposte ai tie-break sono state salvate nel file.]");
        out.println("  [Al prossimo lancio non verranno richieste.]");
        out.println();
    }

    public void gironiIncompleti() {
        out.println("\n  >>> Mancano dati per alcuni gironi. Servono tutti e 8. <<<");
    }

    public void spareggiMancanti() {
        out.println("\n  >>> Risultati spareggi non inseriti. <<<");
        out.println("  >>> Aggiungi la sezione SPAREGGI nel file e riesegui. <<<");
    }
}
