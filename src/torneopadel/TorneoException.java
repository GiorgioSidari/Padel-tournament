package torneopadel;

/** Errore causato dai dati forniti dall'utente, con un messaggio adatto a essergli mostrato. */
public class TorneoException extends RuntimeException {

    public TorneoException(String messaggio) {
        super(messaggio);
    }
}
