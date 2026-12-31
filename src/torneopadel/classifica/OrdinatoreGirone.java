package torneopadel.classifica;

import torneopadel.modello.Girone;
import torneopadel.modello.Squadra;
import torneopadel.tiebreak.ArbitroTieBreak;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

/**
 * Ordina un girone applicando in sequenza i criteri del regolamento:
 * <ol>
 *   <li>punti vittoria</li>
 *   <li>scontri diretti</li>
 *   <li>differenza set</li>
 *   <li>differenza game</li>
 *   <li>monetina</li>
 * </ol>
 */
public final class OrdinatoreGirone {

    private final ArbitroTieBreak arbitro;

    public OrdinatoreGirone(ArbitroTieBreak arbitro) {
        this.arbitro = arbitro;
    }

    public Girone ordina(Girone girone) {
        int numero = girone.numero();
        List<Squadra> classifica = ordina(girone.squadre(), CriteriOrdinamento.VITTORIE,
                pari -> risolviParitaVittorie(numero, pari));
        return new Girone(numero, classifica);
    }

    private List<Squadra> risolviParitaVittorie(int girone, List<Squadra> pari) {
        arbitro.iniziaParita(girone, pari);
        Map<Squadra, Integer> vinti = contaScontriDirettiVinti(girone, pari);
        List<Squadra> ordinate = ordina(pari,
                Comparator.<Squadra>comparingInt(vinti::get).reversed(),
                ancoraPari -> ordinaPerDifferenze(girone, ancoraPari));
        arbitro.concludiParita();
        return ordinate;
    }

    private Map<Squadra, Integer> contaScontriDirettiVinti(int girone, List<Squadra> pari) {
        Map<Squadra, Integer> vinti = new HashMap<>();
        pari.forEach(squadra -> vinti.put(squadra, 0));

        for (int i = 0; i < pari.size(); i++) {
            for (int j = i + 1; j < pari.size(); j++) {
                Squadra vincitrice =
                        arbitro.vincitriceScontroDiretto(girone, pari.get(i), pari.get(j));
                vinti.merge(vincitrice, 1, Integer::sum);
            }
        }
        return vinti;
    }

    private List<Squadra> ordinaPerDifferenze(int girone, List<Squadra> pari) {
        return ordina(pari, CriteriOrdinamento.DIFFERENZE, ancoraPari -> {
            arbitro.segnalaParitaDifferenze(ancoraPari);
            return ordinaConMonetina(girone, 1, ancoraPari);
        });
    }

    /** Assegna una posizione per lancio, finché resta una sola squadra. */
    private List<Squadra> ordinaConMonetina(int girone, int posizione, List<Squadra> pari) {
        if (pari.size() <= 1) {
            return pari;
        }
        Squadra vincitrice = arbitro.vincitriceMonetina(girone, posizione, pari);
        List<Squadra> restanti = new ArrayList<>(pari);
        restanti.remove(vincitrice);

        List<Squadra> ordinate = new ArrayList<>();
        ordinate.add(vincitrice);
        ordinate.addAll(ordinaConMonetina(girone, posizione + 1, restanti));
        return ordinate;
    }

    /** Ordina secondo il criterio e affida ogni gruppo ancora in parità al criterio successivo. */
    private static List<Squadra> ordina(List<Squadra> squadre, Comparator<Squadra> criterio,
                                        UnaryOperator<List<Squadra>> criterioSuccessivo) {
        List<Squadra> ordinate = new ArrayList<>();
        for (List<Squadra> gruppo : GruppiParita.ordinaERaggruppa(squadre, criterio)) {
            ordinate.addAll(gruppo.size() == 1 ? gruppo : criterioSuccessivo.apply(gruppo));
        }
        return ordinate;
    }
}
