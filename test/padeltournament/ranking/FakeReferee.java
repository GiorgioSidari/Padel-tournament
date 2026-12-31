package padeltournament.ranking;

import padeltournament.model.Team;
import padeltournament.tiebreak.TieBreakReferee;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;

/** Referee with preset answers; fails when asked an unexpected question. */
final class FakeReferee implements TieBreakReferee {

    private final Set<String> headToHeadWins;
    private final Deque<String> coinTossWinners;

    /**
     * @param headToHeadWins      results in the form {@code "winner>loser"}
     * @param coinTossWinners names of the winners, one toss after another
     */
    FakeReferee(Set<String> headToHeadWins, List<String> coinTossWinners) {
        this.headToHeadWins = headToHeadWins;
        this.coinTossWinners = new ArrayDeque<>(coinTossWinners);
    }

    boolean coinTossesUsedUp() {
        return coinTossWinners.isEmpty();
    }

    @Override
    public Team headToHeadWinner(int group, Team a, Team b) {
        if (headToHeadWins.contains(a.name() + ">" + b.name())) {
            return a;
        }
        if (headToHeadWins.contains(b.name() + ">" + a.name())) {
            return b;
        }
        throw new AssertionError("Unexpected head-to-head: " + a + " - " + b);
    }

    @Override
    public Team coinTossWinner(int group, int position, List<Team> teams) {
        String winner = coinTossWinners.remove();
        return teams.stream()
                .filter(team -> team.name().equals(winner))
                .findFirst()
                .orElseThrow(() -> new AssertionError(winner + " is not part of the toss"));
    }

    @Override
    public void startTie(int group, List<Team> teams) {
    }

    @Override
    public void reportDifferenceTie(List<Team> teams) {
    }

    @Override
    public void endTie() {
    }
}
