package padeltournament.file;

import java.util.Arrays;
import java.util.Optional;
import java.util.regex.Pattern;

/** Sections of the tournament file, recognized by their header; Italian headers are also accepted. */
enum FileSection {
    GROUP("(?:GROUP|GIRONE) \\d+"),
    PLAYOFFS("PLAYOFFS|SPAREGGI"),
    TIEBREAK("TIEBREAK");

    private final Pattern header;

    FileSection(String header) {
        this.header = Pattern.compile(header);
    }

    /** The section opened by the line, if the line is a header. */
    static Optional<FileSection> fromHeader(String line) {
        return Arrays.stream(values())
                .filter(section -> section.header.matcher(line.trim()).matches())
                .findFirst();
    }
}
