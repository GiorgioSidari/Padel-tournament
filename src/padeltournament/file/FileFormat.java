package padeltournament.file;

import java.util.Optional;

/** Syntax elements shared by all file sections. */
final class FileFormat {

    static final String SEPARATOR = " ; ";

    private static final String COMMENT = "#";

    private FileFormat() {
    }

    static boolean isComment(String line) {
        return line.trim().startsWith(COMMENT);
    }

    static String[] fields(String line) {
        return line.split("\\s*;\\s*");
    }

    static Optional<Integer> parseInteger(String text) {
        try {
            return Optional.of(Integer.parseInt(text.trim()));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
