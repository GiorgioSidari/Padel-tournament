package padeltournament.model;

/** A team with its group-stage results. */
public record Team(String name, int group, int wins, int setDiff, int gameDiff) {
}
