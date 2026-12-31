package torneopadel.tiebreak;

import torneopadel.modello.Squadra;

import java.util.List;

/**
 * Costruisce le chiavi che identificano le risposte nel file.
 * Cambiarne il formato rende illeggibili le risposte già salvate.
 */
public final class ChiaviTieBreak {

    private ChiaviTieBreak() {
    }

    public static String scontroDiretto(int girone, Squadra a, Squadra b) {
        return "G%d_SD_%s_vs_%s".formatted(girone, normalizza(a), normalizza(b));
    }

    public static String monetina(int girone, int posizione, List<Squadra> squadre) {
        Squadra prima = squadre.get(0);
        Squadra ultima = squadre.get(squadre.size() - 1);
        return "G%d_MON_%d_%s_%s".formatted(
                girone, posizione, normalizza(prima), normalizza(ultima));
    }

    private static String normalizza(Squadra squadra) {
        return squadra.nome().replaceAll("[^a-zA-Z0-9]", "_");
    }
}
