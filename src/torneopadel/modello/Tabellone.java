package torneopadel.modello;

import java.util.List;

/** Un tabellone a eliminazione diretta, con l'articolo del regolamento che lo definisce. */
public record Tabellone(String nome, int articolo, List<Partita> ottavi) {

    public Tabellone {
        ottavi = List.copyOf(ottavi);
    }

    /** L'ottavo con il numero indicato, contando da 1. */
    public Partita ottavo(int numero) {
        return ottavi.get(numero - 1);
    }
}
