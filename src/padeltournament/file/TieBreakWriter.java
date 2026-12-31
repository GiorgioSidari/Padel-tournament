package padeltournament.file;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Saves tiebreak answers to the tournament file, leaving the other sections untouched. */
public final class TieBreakWriter {

    private TieBreakWriter() {
    }

    public static void save(Path file, Map<String, Integer> answers) throws IOException {
        List<String> lines = withoutTieBreak(TextFile.readLines(file));
        lines.add("");
        lines.add(FileSection.TIEBREAK.name());
        answers.forEach((key, answer) ->
                lines.add(key + FileFormat.SEPARATOR + answer));
        TextFile.writeLines(file, lines);
    }

    /** Removes the TIEBREAK section, keeping the comments and sections that follow it. */
    private static List<String> withoutTieBreak(List<String> lines) {
        List<String> kept = new ArrayList<>();
        boolean inTieBreak = false;
        for (String line : lines) {
            Optional<FileSection> section = FileSection.fromHeader(line);
            if (section.isPresent()) {
                inTieBreak = section.get() == FileSection.TIEBREAK;
            }
            if (!inTieBreak || FileFormat.isComment(line)) {
                kept.add(line);
            }
        }
        return kept;
    }
}
