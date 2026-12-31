package padeltournament.model;

/** Placement within a group, from first to fourth. */
public enum Tier {
    FIRST, SECOND, THIRD, FOURTH;

    /** Zero-based index of the tier in a group ranking. */
    public int index() {
        return ordinal();
    }
}
