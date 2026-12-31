package padeltournament.model;

/** A playoff whose outcome is known. */
public record PlayedPlayoff(Playoff playoff, PlayoffOutcome outcome) {

    public Team winner() {
        return switch (outcome) {
            case SECOND_WINS -> playoff.second();
            case THIRD_WINS -> playoff.third();
        };
    }

    public Team loser() {
        return switch (outcome) {
            case SECOND_WINS -> playoff.third();
            case THIRD_WINS -> playoff.second();
        };
    }
}
