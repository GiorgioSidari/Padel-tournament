package torneopadel.tiebreak;

import torneopadel.modello.Squadra;

import java.util.List;

/** Fornisce le decisioni che non si possono ricavare dai dati e segue la risoluzione delle parità. */
public interface ArbitroTieBreak {

    void iniziaParita(int girone, List<Squadra> squadre);

    Squadra vincitriceScontroDiretto(int girone, Squadra a, Squadra b);

    void segnalaParitaDifferenze(List<Squadra> squadre);

    /** @param posizione progressivo del lancio, da 1, tra squadre in parità totale */
    Squadra vincitriceMonetina(int girone, int posizione, List<Squadra> squadre);

    void concludiParita();
}
