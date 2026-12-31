package padeltournament.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GroupTest {

    private static final Team A = new Team("A", 1, 3, 0, 0);
    private static final Team B = new Team("B", 1, 2, 0, 0);

    @Test
    void returnsTheTeamInTheTier() {
        assertEquals(Optional.of(B), new Group(1, List.of(A, B)).teamIn(Tier.SECOND));
    }

    @Test
    void teamIsAbsentWhenTheGroupIsTooSmall() {
        assertEquals(Optional.empty(), new Group(1, List.of(A, B)).teamIn(Tier.THIRD));
    }

    @Test
    void isCompleteWithFourTeams() {
        assertFalse(new Group(1, List.of(A, B, A)).isComplete());
        assertTrue(new Group(1, List.of(A, B, A, B)).isComplete());
    }
}
