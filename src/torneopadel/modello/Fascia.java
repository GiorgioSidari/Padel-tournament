package torneopadel.modello;

/** Piazzamento nel girone, dalla prima alla quarta posizione. */
public enum Fascia {
    PRIME, SECONDE, TERZE, QUARTE;

    /** Indice (da zero) della fascia nella classifica di un girone. */
    public int indice() {
        return ordinal();
    }
}
