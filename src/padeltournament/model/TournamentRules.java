package padeltournament.model;

/** Constants defining the tournament format. */
public final class TournamentRules {

    public static final int GROUP_COUNT = 8;
    public static final int TEAMS_PER_GROUP = 4;

    /** Each group sends its second- and third-placed teams to the playoffs. */
    public static final int PLAYOFF_COUNT = GROUP_COUNT;

    private TournamentRules() {
    }
}
