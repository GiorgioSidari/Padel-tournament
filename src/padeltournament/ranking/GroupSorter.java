package padeltournament.ranking;

import padeltournament.model.Group;
import padeltournament.model.Team;
import padeltournament.tiebreak.TieBreakReferee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

/**
 * Sorts a group by applying the criteria of the rules in sequence:
 * <ol>
 *   <li>wins</li>
 *   <li>head-to-head</li>
 *   <li>set difference</li>
 *   <li>game difference</li>
 *   <li>coin toss</li>
 * </ol>
 */
public final class GroupSorter {

    private final TieBreakReferee referee;

    public GroupSorter(TieBreakReferee referee) {
        this.referee = referee;
    }

    public Group sort(Group group) {
        int number = group.number();
        List<Team> ranking = sort(group.teams(), RankingCriteria.WINS,
                tied -> resolveWinsTie(number, tied));
        return new Group(number, ranking);
    }

    private List<Team> resolveWinsTie(int group, List<Team> tied) {
        referee.startTie(group, tied);
        Map<Team, Integer> headToHeadWins = countHeadToHeadWins(group, tied);
        List<Team> sorted = sort(tied,
                Comparator.<Team>comparingInt(headToHeadWins::get).reversed(),
                stillTied -> sortByDifferences(group, stillTied));
        referee.endTie();
        return sorted;
    }

    private Map<Team, Integer> countHeadToHeadWins(int group, List<Team> tied) {
        Map<Team, Integer> headToHeadWins = new HashMap<>();
        tied.forEach(team -> headToHeadWins.put(team, 0));

        for (int i = 0; i < tied.size(); i++) {
            for (int j = i + 1; j < tied.size(); j++) {
                Team winner =
                        referee.headToHeadWinner(group, tied.get(i), tied.get(j));
                headToHeadWins.merge(winner, 1, Integer::sum);
            }
        }
        return headToHeadWins;
    }

    private List<Team> sortByDifferences(int group, List<Team> tied) {
        return sort(tied, RankingCriteria.DIFFERENCES, stillTied -> {
            referee.reportDifferenceTie(stillTied);
            return sortByCoinToss(group, 1, stillTied);
        });
    }

    /** Assigns one position per toss until a single team is left. */
    private List<Team> sortByCoinToss(int group, int position, List<Team> tied) {
        if (tied.size() <= 1) {
            return tied;
        }
        Team winner = referee.coinTossWinner(group, position, tied);
        List<Team> remaining = new ArrayList<>(tied);
        remaining.remove(winner);

        List<Team> sorted = new ArrayList<>();
        sorted.add(winner);
        sorted.addAll(sortByCoinToss(group, position + 1, remaining));
        return sorted;
    }

    /** Sorts by the criterion and hands each group still tied to the next criterion. */
    private static List<Team> sort(List<Team> teams, Comparator<Team> criterion,
                                        UnaryOperator<List<Team>> nextCriterion) {
        List<Team> sorted = new ArrayList<>();
        for (List<Team> group : TieGroups.sortAndGroup(teams, criterion)) {
            sorted.addAll(group.size() == 1 ? group : nextCriterion.apply(group));
        }
        return sorted;
    }
}
