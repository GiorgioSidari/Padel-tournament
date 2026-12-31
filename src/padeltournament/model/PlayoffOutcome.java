package padeltournament.model;

import java.util.Optional;

/** Outcome of a playoff between a second- and a third-placed team. */
public enum PlayoffOutcome {
    SECOND_WINS, THIRD_WINS;

    /** Converts the code used in the file: 1 = second place wins, 2 = third place wins. */
    public static Optional<PlayoffOutcome> fromCode(int code) {
        return switch (code) {
            case 1 -> Optional.of(SECOND_WINS);
            case 2 -> Optional.of(THIRD_WINS);
            default -> Optional.empty();
        };
    }
}
