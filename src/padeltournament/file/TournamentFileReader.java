package padeltournament.file;

import padeltournament.TournamentException;
import padeltournament.model.Group;
import padeltournament.model.PlayoffOutcome;
import padeltournament.model.Team;
import padeltournament.model.TournamentData;
import padeltournament.model.TournamentRules;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** Reads the tournament file. Placeholder rows (e.g. {@code <team>}) are ignored. */
public final class TournamentFileReader {

    private static final int TEAM_FIELDS = 4;
    private static final int TIEBREAK_FIELDS = 2;

    private final List<List<Team>> teamsByGroup =
            Stream.generate(() -> (List<Team>) new ArrayList<Team>())
                    .limit(TournamentRules.GROUP_COUNT)
                    .toList();
    private final Map<String, Integer> tieBreakAnswers = new LinkedHashMap<>();
    private List<PlayoffOutcome> playoffOutcomes = List.of();

    private Optional<FileSection> currentSection = Optional.empty();
    private int currentGroup;

    private TournamentFileReader() {
    }

    public static TournamentData read(Path file) throws IOException {
        TournamentFileReader reader = new TournamentFileReader();
        TextFile.readLines(file).stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty() && !FileFormat.isComment(line))
                .forEach(reader::process);
        return reader.data();
    }

    private TournamentData data() {
        List<Group> groups = IntStream.range(0, teamsByGroup.size())
                .mapToObj(i -> new Group(i + 1, teamsByGroup.get(i)))
                .toList();
        return new TournamentData(groups, playoffOutcomes, tieBreakAnswers);
    }

    private void process(String line) {
        Optional<FileSection> newSection = FileSection.fromHeader(line);
        if (newSection.isPresent()) {
            open(newSection.get(), line);
        } else {
            currentSection.ifPresent(section -> processContent(section, line));
        }
    }

    private void open(FileSection section, String header) {
        currentSection = Optional.of(section);
        if (section == FileSection.GROUP) {
            currentGroup = groupNumber(header);
        }
    }

    private static int groupNumber(String header) {
        return FileFormat.parseInteger(header.split(" ")[1])
                .filter(number -> number >= 1 && number <= TournamentRules.GROUP_COUNT)
                .orElseThrow(() -> new TournamentException(
                        "invalid \"%s\": groups range from 1 to %d."
                                .formatted(header, TournamentRules.GROUP_COUNT)));
    }

    private void processContent(FileSection section, String line) {
        switch (section) {
            case GROUP -> processTeam(line);
            case PLAYOFFS -> processPlayoffs(line);
            case TIEBREAK -> processTieBreak(line);
        }
    }

    private void processTeam(String line) {
        String[] fields = FileFormat.fields(line);
        if (fields.length != TEAM_FIELDS || fields[0].contains("<")) {
            return;
        }
        teamsByGroup.get(currentGroup - 1).add(new Team(
                fields[0],
                currentGroup,
                requiredInteger(fields[1], line),
                requiredInteger(fields[2], line),
                requiredInteger(fields[3], line)));
    }

    private static int requiredInteger(String text, String line) {
        return FileFormat.parseInteger(text).orElseThrow(() -> new TournamentException(
                "\"%s\" is not an integer, in line: %s".formatted(text, line)));
    }

    /** Until the line has a number for every playoff, the results are considered absent. */
    private void processPlayoffs(String line) {
        String[] values = line.replaceAll("[;<>]", "").trim().split("\\s+");
        List<Integer> codes = Arrays.stream(values)
                .map(FileFormat::parseInteger)
                .flatMap(Optional::stream)
                .toList();
        if (values.length != TournamentRules.PLAYOFF_COUNT || codes.size() != values.length) {
            return;
        }
        playoffOutcomes = codes.stream().map(TournamentFileReader::outcome).toList();
    }

    private static PlayoffOutcome outcome(int code) {
        return PlayoffOutcome.fromCode(code).orElseThrow(() -> new TournamentException(
                "invalid playoff result %d: use 1 (second place wins) or 2 (third place wins)."
                        .formatted(code)));
    }

    private void processTieBreak(String line) {
        String[] fields = FileFormat.fields(line);
        if (fields.length == TIEBREAK_FIELDS) {
            FileFormat.parseInteger(fields[1])
                    .ifPresent(answer -> tieBreakAnswers.put(fields[0], answer));
        }
    }
}
