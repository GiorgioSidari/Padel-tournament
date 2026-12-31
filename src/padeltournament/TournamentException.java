package padeltournament;

/** Error caused by user-supplied data, with a message suitable for display. */
public class TournamentException extends RuntimeException {

    public TournamentException(String message) {
        super(message);
    }
}
