package padeltournament;

import padeltournament.bracket.BracketGenerator;
import padeltournament.bracket.PlayoffGenerator;
import padeltournament.console.BracketPrinter;
import padeltournament.console.ConsoleReader;
import padeltournament.console.ConsoleReferee;
import padeltournament.console.MessagePrinter;
import padeltournament.console.PlayoffPrinter;
import padeltournament.console.RankingPrinter;
import padeltournament.file.TieBreakWriter;
import padeltournament.file.TournamentFileReader;
import padeltournament.model.Group;
import padeltournament.model.PlayedPlayoff;
import padeltournament.model.Playoff;
import padeltournament.model.PlayoffOutcome;
import padeltournament.model.Tier;
import padeltournament.model.TournamentData;
import padeltournament.ranking.GroupSorter;
import padeltournament.ranking.OverallRanking;
import padeltournament.tiebreak.TieBreakArchive;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Runs the tournament phases in order: reading, rankings, playoffs and round-of-16 brackets. */
public final class TournamentRunner {

    private final ConsoleReader consoleReader;
    private final PrintStream out;
    private final MessagePrinter messages;
    private final RankingPrinter rankingPrinter;
    private final PlayoffPrinter playoffPrinter;
    private final BracketPrinter bracketPrinter;

    public TournamentRunner(InputStream in, PrintStream out) {
        this.out = out;
        this.consoleReader = new ConsoleReader(in, out);
        this.messages = new MessagePrinter(out);
        this.rankingPrinter = new RankingPrinter(out);
        this.playoffPrinter = new PlayoffPrinter(out);
        this.bracketPrinter = new BracketPrinter(out);
    }

    public void run(Path file) throws IOException {
        TournamentData data = TournamentFileReader.read(file);

        List<Group> groups = sortGroups(data, file);
        messages.title("CAMPLUS PADEL CUP 2026 - MEN'S TOURNAMENT");
        rankingPrinter.groups(groups);

        OverallRanking ranking = new OverallRanking(groups);
        rankingPrinter.overall(ranking);

        if (!groups.stream().allMatch(Group::isComplete)) {
            messages.incompleteGroups();
            return;
        }

        List<Playoff> playoffs = PlayoffGenerator.pair(
                ranking.tier(Tier.SECOND), ranking.tier(Tier.THIRD));
        playoffPrinter.matchups(playoffs);

        Optional<List<PlayoffOutcome>> outcomes = data.playoffOutcomes();
        if (outcomes.isEmpty()) {
            messages.missingPlayoffs();
            return;
        }

        List<PlayedPlayoff> played = PlayoffGenerator.applyOutcomes(playoffs, outcomes.get());
        playoffPrinter.results(played);

        bracketPrinter.print(
                BracketGenerator.gold(ranking.tier(Tier.FIRST), played));
        bracketPrinter.print(
                BracketGenerator.silver(ranking.tier(Tier.FOURTH), played));
    }

    /** Sorts the groups, resolving ties, and saves any new answers to the file. */
    private List<Group> sortGroups(TournamentData data, Path file) throws IOException {
        TieBreakArchive archive = new TieBreakArchive(data.tieBreakAnswers());
        GroupSorter sorter =
                new GroupSorter(new ConsoleReferee(archive, consoleReader, out));

        List<Group> sorted = data.groups().stream().map(sorter::sort).toList();

        if (archive.hasNewAnswers()) {
            TieBreakWriter.save(file, archive.all());
            messages.tieBreaksSaved();
        }
        return sorted;
    }
}
