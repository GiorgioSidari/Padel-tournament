package padeltournament.tiebreak;

import padeltournament.model.Team;

import java.util.List;

/** Makes the decisions the data cannot settle and is notified as ties are resolved. */
public interface TieBreakReferee {

    void startTie(int group, List<Team> teams);

    Team headToHeadWinner(int group, Team a, Team b);

    void reportDifferenceTie(List<Team> teams);

    /** @param position toss number, from 1, among completely tied teams */
    Team coinTossWinner(int group, int position, List<Team> teams);

    void endTie();
}
