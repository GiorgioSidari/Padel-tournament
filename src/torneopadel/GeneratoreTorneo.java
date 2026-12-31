package torneopadel;

import torneopadel.classifica.ClassificaGenerale;
import torneopadel.classifica.OrdinatoreGirone;
import torneopadel.console.ArbitroConsole;
import torneopadel.console.LettoreConsole;
import torneopadel.console.StampaClassifiche;
import torneopadel.console.StampaMessaggi;
import torneopadel.console.StampaSpareggi;
import torneopadel.console.StampaTabellone;
import torneopadel.file.LettoreFileTorneo;
import torneopadel.file.ScrittoreTieBreak;
import torneopadel.modello.DatiTorneo;
import torneopadel.modello.EsitoSpareggio;
import torneopadel.modello.Fascia;
import torneopadel.modello.Girone;
import torneopadel.modello.Spareggio;
import torneopadel.modello.SpareggioGiocato;
import torneopadel.tabellone.GeneratoreSpareggi;
import torneopadel.tabellone.GeneratoreTabelloni;
import torneopadel.tiebreak.ArchivioTieBreak;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Coordina le fasi del torneo: lettura, classifiche, spareggi e tabelloni degli ottavi. */
public final class GeneratoreTorneo {

    private final LettoreConsole lettoreConsole;
    private final PrintStream out;
    private final StampaMessaggi messaggi;
    private final StampaClassifiche stampaClassifiche;
    private final StampaSpareggi stampaSpareggi;
    private final StampaTabellone stampaTabellone;

    public GeneratoreTorneo(InputStream in, PrintStream out) {
        this.out = out;
        this.lettoreConsole = new LettoreConsole(in, out);
        this.messaggi = new StampaMessaggi(out);
        this.stampaClassifiche = new StampaClassifiche(out);
        this.stampaSpareggi = new StampaSpareggi(out);
        this.stampaTabellone = new StampaTabellone(out);
    }

    public void esegui(Path file) throws IOException {
        DatiTorneo dati = LettoreFileTorneo.leggi(file);

        List<Girone> gironi = ordinaGironi(dati, file);
        messaggi.titolo("CAMPLUS PADEL CUP 2026 - TORNEO MASCHILE");
        stampaClassifiche.gironi(gironi);

        ClassificaGenerale classifica = new ClassificaGenerale(gironi);
        stampaClassifiche.generale(classifica);

        if (!gironi.stream().allMatch(Girone::completo)) {
            messaggi.gironiIncompleti();
            return;
        }

        List<Spareggio> spareggi = GeneratoreSpareggi.accoppia(
                classifica.fascia(Fascia.SECONDE), classifica.fascia(Fascia.TERZE));
        stampaSpareggi.accoppiamenti(spareggi);

        Optional<List<EsitoSpareggio>> esiti = dati.esitiSpareggi();
        if (esiti.isEmpty()) {
            messaggi.spareggiMancanti();
            return;
        }

        List<SpareggioGiocato> giocati = GeneratoreSpareggi.applicaEsiti(spareggi, esiti.get());
        stampaSpareggi.risultati(giocati);

        stampaTabellone.stampa(
                GeneratoreTabelloni.gold(classifica.fascia(Fascia.PRIME), giocati));
        stampaTabellone.stampa(
                GeneratoreTabelloni.silver(classifica.fascia(Fascia.QUARTE), giocati));
    }

    /** Ordina i gironi risolvendo le parità e salva nel file le eventuali nuove risposte. */
    private List<Girone> ordinaGironi(DatiTorneo dati, Path file) throws IOException {
        ArchivioTieBreak archivio = new ArchivioTieBreak(dati.risposteTieBreak());
        OrdinatoreGirone ordinatore =
                new OrdinatoreGirone(new ArbitroConsole(archivio, lettoreConsole, out));

        List<Girone> ordinati = dati.gironi().stream().map(ordinatore::ordina).toList();

        if (archivio.haNuoveRisposte()) {
            ScrittoreTieBreak.salva(file, archivio.tutte());
            messaggi.tieBreakSalvati();
        }
        return ordinati;
    }
}
