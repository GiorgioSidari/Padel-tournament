package padeltournament.model;

import java.util.List;

/** A knockout bracket, with the article of the rules that defines it. */
public record Bracket(String name, int article, List<Match> roundOf16) {

    public Bracket {
        roundOf16 = List.copyOf(roundOf16);
    }

    /** The round-of-16 match with the given number, counting from 1. */
    public Match roundOf16Match(int number) {
        return roundOf16.get(number - 1);
    }
}
