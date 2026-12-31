package torneopadel.classifica;

import torneopadel.modello.Squadra;
import torneopadel.tiebreak.ArbitroTieBreak;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;

/** Arbitro con risposte prestabilite; fallisce se riceve una domanda non prevista. */
final class ArbitroFinto implements ArbitroTieBreak {

    private final Set<String> scontriVinti;
    private final Deque<String> vincitriciMonetina;

    /**
     * @param scontriVinti       scontri nella forma {@code "vincitrice>perdente"}
     * @param vincitriciMonetina nomi delle vincitrici, un lancio dopo l'altro
     */
    ArbitroFinto(Set<String> scontriVinti, List<String> vincitriciMonetina) {
        this.scontriVinti = scontriVinti;
        this.vincitriciMonetina = new ArrayDeque<>(vincitriciMonetina);
    }

    boolean monetineEsaurite() {
        return vincitriciMonetina.isEmpty();
    }

    @Override
    public Squadra vincitriceScontroDiretto(int girone, Squadra a, Squadra b) {
        if (scontriVinti.contains(a.nome() + ">" + b.nome())) {
            return a;
        }
        if (scontriVinti.contains(b.nome() + ">" + a.nome())) {
            return b;
        }
        throw new AssertionError("Scontro diretto non previsto: " + a + " - " + b);
    }

    @Override
    public Squadra vincitriceMonetina(int girone, int posizione, List<Squadra> squadre) {
        String vincitrice = vincitriciMonetina.remove();
        return squadre.stream()
                .filter(squadra -> squadra.nome().equals(vincitrice))
                .findFirst()
                .orElseThrow(() -> new AssertionError(vincitrice + " non partecipa al lancio"));
    }

    @Override
    public void iniziaParita(int girone, List<Squadra> squadre) {
    }

    @Override
    public void segnalaParitaDifferenze(List<Squadra> squadre) {
    }

    @Override
    public void concludiParita() {
    }
}
