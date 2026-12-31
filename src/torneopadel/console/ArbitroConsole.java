package torneopadel.console;

import torneopadel.modello.Squadra;
import torneopadel.tiebreak.ArbitroTieBreak;
import torneopadel.tiebreak.ArchivioTieBreak;
import torneopadel.tiebreak.ChiaviTieBreak;

import java.io.PrintStream;
import java.util.List;
import java.util.Optional;

/** Arbitro che usa le risposte già salvate e chiede all'utente quelle mancanti. */
public final class ArbitroConsole implements ArbitroTieBreak {

    private final ArchivioTieBreak archivio;
    private final LettoreConsole lettore;
    private final PrintStream out;

    public ArbitroConsole(ArchivioTieBreak archivio, LettoreConsole lettore, PrintStream out) {
        this.archivio = archivio;
        this.lettore = lettore;
        this.out = out;
    }

    @Override
    public void iniziaParita(int girone, List<Squadra> squadre) {
        out.println();
        out.println("  ┌─ SPAREGGIO CLASSIFICA - GIRONE " + girone + " " + "─".repeat(29));
        out.println("  │  Le seguenti squadre hanno lo stesso numero di punti vittoria:");
        stampaElencoNumerato("    ", squadre);
        out.println("  │");
        out.println("  │  [Criterio 2: SCONTRI DIRETTI]");
    }

    @Override
    public Squadra vincitriceScontroDiretto(int girone, Squadra a, Squadra b) {
        List<Squadra> sfidanti = List.of(a, b);
        String chiave = ChiaviTieBreak.scontroDiretto(girone, a, b);

        Optional<Squadra> salvata = vincitriceSalvata(chiave, sfidanti);
        if (salvata.isPresent()) {
            out.printf("  │  %s  vs  %s  →  %s  [salvato]%n",
                    a.nome(), b.nome(), salvata.get().nome());
            return salvata.get();
        }

        out.println("  │  Chi ha vinto lo scontro diretto tra:");
        stampaElencoNumerato("  │    ", sfidanti);
        out.print("  │  Inserisci 1 o 2: ");
        return chiediVincitrice(chiave, sfidanti);
    }

    @Override
    public void segnalaParitaDifferenze(List<Squadra> squadre) {
        out.println("  │");
        out.println("  │  [Criterio 3+4: diff. set e diff. game identici per:]");
        for (Squadra squadra : squadre) {
            out.printf("  │    - %s  (dSet=%+d, dGame=%+d)%n",
                    squadra.nome(), squadra.diffSet(), squadra.diffGame());
        }
    }

    @Override
    public Squadra vincitriceMonetina(int girone, int posizione, List<Squadra> squadre) {
        String chiave = ChiaviTieBreak.monetina(girone, posizione, squadre);

        Optional<Squadra> salvata = vincitriceSalvata(chiave, squadre);
        if (salvata.isPresent()) {
            out.printf("  │  [Monetina] Vincitore: %s  [salvato]%n", salvata.get().nome());
            return salvata.get();
        }

        out.println("  │");
        out.println("  │  [Criterio 5: LANCIO DELLA MONETINA]");
        out.println("  │  Parità totale. Chi ha vinto il lancio della monetina?");
        stampaElencoNumerato("  │    ", squadre);
        out.print("  │  Inserisci il numero della squadra vincitrice: ");
        return chiediVincitrice(chiave, squadre);
    }

    @Override
    public void concludiParita() {
        out.println("  └" + "─".repeat(65));
    }

    private Optional<Squadra> vincitriceSalvata(String chiave, List<Squadra> squadre) {
        return archivio.cerca(chiave, squadre.size()).map(numero -> squadre.get(numero - 1));
    }

    private Squadra chiediVincitrice(String chiave, List<Squadra> squadre) {
        int numero = lettore.leggiIntero(1, squadre.size());
        archivio.registra(chiave, numero);
        return squadre.get(numero - 1);
    }

    private void stampaElencoNumerato(String rientro, List<Squadra> squadre) {
        for (int i = 0; i < squadre.size(); i++) {
            out.printf("%s%d) %s%n", rientro, i + 1, squadre.get(i).nome());
        }
    }
}
