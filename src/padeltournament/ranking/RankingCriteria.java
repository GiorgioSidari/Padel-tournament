package padeltournament.ranking;

import padeltournament.model.Team;

import java.util.Comparator;

/** Numeric criteria for ranking teams, best to worst. */
final class RankingCriteria {

    static final Comparator<Team> WINS =
            Comparator.comparingInt(Team::wins).reversed();

    static final Comparator<Team> DIFFERENCES =
            Comparator.comparingInt(Team::setDiff)
                    .thenComparingInt(Team::gameDiff)
                    .reversed();

    static final Comparator<Team> WINS_AND_DIFFERENCES = WINS.thenComparing(DIFFERENCES);

    private RankingCriteria() {
    }
}
