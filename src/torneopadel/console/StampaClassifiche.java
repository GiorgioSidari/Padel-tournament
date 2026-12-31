package torneopadel.console;

import torneopadel.classifica.ClassificaGenerale;
import torneopadel.modello.Fascia;
import torneopadel.modello.Girone;
import torneopadel.modello.Squadra;

import java.io.PrintStream;
import java.util.List;

/** Stampa le classifiche dei gironi e quelle generali. */
public final class StampaClassifiche {

    private final PrintStream out;

    public StampaClassifiche(PrintStream out) {
        this.out = out;
    }

    public void gironi(List<Girone> gironi) {
        gironi.stream().filter(girone -> !girone.vuoto()).forEach(this::girone);
    }

    public void generale(ClassificaGenerale classifica) {
        for (Fascia fascia : Fascia.values()) {
            fascia(fascia, classifica.fascia(fascia));
        }
    }

    private void girone(Girone girone) {
        out.println("== GIRONE " + girone.numero() + " " + "=".repeat(55));
        out.printf("  %-3s %-30s %4s %5s %6s%n", "Pos", "Squadra", "V", "dSet", "dGame");
        List<Squadra> squadre = girone.squadre();
        for (int i = 0; i < squadre.size(); i++) {
            Squadra squadra = squadre.get(i);
            out.printf("  %d.  %-30s %4d %+5d %+6d%n", i + 1, squadra.nome(),
                    squadra.vittorie(), squadra.diffSet(), squadra.diffGame());
        }
        out.println();
    }

    private void fascia(Fascia fascia, List<Squadra> squadre) {
        out.println("\n  CLASSIFICA GENERALE - " + fascia);
        out.printf("  %-4s %-30s %4s %5s %6s  %s%n",
                "Rank", "Squadra", "V", "dSet", "dGame", "Girone");
        out.println("  " + "-".repeat(75));
        for (int i = 0; i < squadre.size(); i++) {
            Squadra squadra = squadre.get(i);
            out.printf("  %d.   %-30s %4d %+5d %+6d  G%d%n", i + 1, squadra.nome(),
                    squadra.vittorie(), squadra.diffSet(), squadra.diffGame(), squadra.girone());
        }
    }
}
