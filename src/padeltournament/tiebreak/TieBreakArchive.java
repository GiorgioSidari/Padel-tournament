package padeltournament.tiebreak;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Tiebreak answers: those already saved in the file and those given during this run. */
public final class TieBreakArchive {

    private final Map<String, Integer> saved;
    private final Map<String, Integer> added = new LinkedHashMap<>();

    public TieBreakArchive(Map<String, Integer> saved) {
        this.saved = new LinkedHashMap<>(saved);
    }

    /** The answer saved for the key, if present and between 1 and {@code max}. */
    public Optional<Integer> find(String key, int max) {
        return Optional.ofNullable(saved.get(key))
                .filter(answer -> answer >= 1 && answer <= max);
    }

    public void add(String key, int answer) {
        added.put(key, answer);
    }

    public boolean hasNewAnswers() {
        return !added.isEmpty();
    }

    public Map<String, Integer> all() {
        Map<String, Integer> merged = new LinkedHashMap<>(saved);
        merged.putAll(added);
        return merged;
    }
}
