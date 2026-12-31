package torneopadel.console;

import torneopadel.modello.Partita;
import torneopadel.modello.Squadra;
import torneopadel.modello.Tabellone;

import java.io.PrintStream;
import java.util.List;

/** Stampa un tabellone, prima come elenco degli ottavi e poi come albero. */
public final class StampaTabellone {

    private static final int LARGHEZZA_NOME = 26;
    private static final String FORMATO_SQUADRA = "  %-" + LARGHEZZA_NOME + "s %-4s  ";
    private static final int LARGHEZZA_RIQUADRO = FORMATO_SQUADRA.formatted("", "").length();
    private static final int LARGHEZZA_TITOLO = 92;
    private static final String LINEA_SEMIFINALE = "─".repeat(69);

    private final PrintStream out;

    public StampaTabellone(PrintStream out) {
        this.out = out;
    }

    public void stampa(Tabellone tabellone) {
        out.println();
        Riquadro.stampa(out, "TORNEO %s - OTTAVI DI FINALE (art.%d)"
                .formatted(tabellone.nome(), tabellone.articolo()));
        out.println();
        stampaElenco(tabellone.ottavi());
        out.println();
        stampaAlbero(tabellone);
    }

    private void stampaElenco(List<Partita> ottavi) {
        out.printf("  %-7s %-30s     %-30s%n", "Match", "Squadra A", "Squadra B");
        out.println("  " + "-".repeat(75));
        for (int i = 0; i < ottavi.size(); i++) {
            Partita ottavo = ottavi.get(i);
            out.printf("  Ott.%d   %-30s vs  %-30s%n",
                    i + 1, ottavo.squadraA().nome(), ottavo.squadraB().nome());
        }
    }

    private void stampaAlbero(Tabellone tabellone) {
        stampaTitoloAlbero(tabellone.nome());

        out.println("  ┌─ SEMIFINALE 1 " + LINEA_SEMIFINALE);
        out.println("  │");
        stampaQuarto(tabellone, 1, "  │   ┌─ ", "  │   │", "  │   │   ");
        out.println("  │   │");
        stampaQuarto(tabellone, 4, "  │   └─ ", "  │", "  │       ");
        out.println("  │");

        out.println("  └─────────── FINALE ─── Vinc. Semi 1  vs  Vinc. Semi 2");
        out.println("  ┌───────────");
        out.println("  │");

        out.println("  └─ SEMIFINALE 2 " + LINEA_SEMIFINALE);
        out.println();
        stampaQuarto(tabellone, 2, "      ┌─ ", "      │", "      │   ");
        out.println("      │");
        stampaQuarto(tabellone, 3, "      └─ ", "", "          ");
    }

    private void stampaTitoloAlbero(String nome) {
        String bordo = "═".repeat(LARGHEZZA_TITOLO);
        out.println("  ╔" + bordo + "╗");
        out.println("  ║" + centra("TABELLONE " + nome + " - OTTAVI", LARGHEZZA_TITOLO) + "║");
        out.println("  ╚" + bordo + "╝");
        out.println();
    }

    /** Il quarto n oppone le vincenti dell'ottavo n e del suo simmetrico (1-8, 2-7, 3-6, 4-5). */
    private void stampaQuarto(Tabellone tabellone, int numero,
                              String prefissoTitolo, String separatore, String rientro) {
        int simmetrico = tabellone.ottavi().size() + 1 - numero;
        out.printf("%sQUARTI %d (Vinc.Ott%d vs Vinc.Ott%d)%n",
                prefissoTitolo, numero, numero, simmetrico);
        out.println(separatore);
        stampaPartita(tabellone.ottavo(numero), rientro);
        out.println(separatore);
        stampaPartita(tabellone.ottavo(simmetrico), rientro);
        out.println(separatore);
    }

    private void stampaPartita(Partita partita, String rientro) {
        String bordo = "─".repeat(LARGHEZZA_RIQUADRO);
        out.println(rientro + "┌" + bordo + "┐");
        stampaRiga(rigaSquadra(partita.squadraA()), rientro);
        stampaRiga("          vs", rientro);
        stampaRiga(rigaSquadra(partita.squadraB()), rientro);
        out.println(rientro + "└" + bordo + "┘");
    }

    private void stampaRiga(String contenuto, String rientro) {
        out.printf("%s│%-" + LARGHEZZA_RIQUADRO + "s│%n", rientro, contenuto);
    }

    private static String rigaSquadra(Squadra squadra) {
        return FORMATO_SQUADRA.formatted(
                tronca(squadra.nome(), LARGHEZZA_NOME), "(G" + squadra.girone() + ")");
    }

    private static String centra(String testo, int larghezza) {
        int spazi = Math.max(0, larghezza - testo.length());
        int sinistra = spazi / 2;
        return " ".repeat(sinistra) + testo + " ".repeat(spazi - sinistra);
    }

    private static String tronca(String testo, int massimo) {
        return testo.length() <= massimo ? testo : testo.substring(0, massimo - 2) + "..";
    }
}
