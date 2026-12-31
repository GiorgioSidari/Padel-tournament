package torneopadel.file;

import torneopadel.TorneoException;
import torneopadel.modello.DatiTorneo;
import torneopadel.modello.EsitoSpareggio;
import torneopadel.modello.Girone;
import torneopadel.modello.RegoleTorneo;
import torneopadel.modello.Squadra;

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

/** Legge il file del torneo. Le righe segnaposto (es. {@code <squadra>}) vengono ignorate. */
public final class LettoreFileTorneo {

    private static final int CAMPI_SQUADRA = 4;
    private static final int CAMPI_TIEBREAK = 2;

    private final List<List<Squadra>> squadrePerGirone =
            Stream.generate(() -> (List<Squadra>) new ArrayList<Squadra>())
                    .limit(RegoleTorneo.NUMERO_GIRONI)
                    .toList();
    private final Map<String, Integer> risposteTieBreak = new LinkedHashMap<>();
    private List<EsitoSpareggio> esitiSpareggi = List.of();

    private Optional<SezioneFile> sezioneCorrente = Optional.empty();
    private int gironeCorrente;

    private LettoreFileTorneo() {
    }

    public static DatiTorneo leggi(Path file) throws IOException {
        LettoreFileTorneo lettore = new LettoreFileTorneo();
        FileTesto.leggiRighe(file).stream()
                .map(String::trim)
                .filter(riga -> !riga.isEmpty() && !FormatoFile.commento(riga))
                .forEach(lettore::elabora);
        return lettore.dati();
    }

    private DatiTorneo dati() {
        List<Girone> gironi = IntStream.range(0, squadrePerGirone.size())
                .mapToObj(i -> new Girone(i + 1, squadrePerGirone.get(i)))
                .toList();
        return new DatiTorneo(gironi, esitiSpareggi, risposteTieBreak);
    }

    private void elabora(String riga) {
        Optional<SezioneFile> nuovaSezione = SezioneFile.daIntestazione(riga);
        if (nuovaSezione.isPresent()) {
            apri(nuovaSezione.get(), riga);
        } else {
            sezioneCorrente.ifPresent(sezione -> elaboraContenuto(sezione, riga));
        }
    }

    private void apri(SezioneFile sezione, String intestazione) {
        sezioneCorrente = Optional.of(sezione);
        if (sezione == SezioneFile.GIRONE) {
            gironeCorrente = numeroGirone(intestazione);
        }
    }

    private static int numeroGirone(String intestazione) {
        return FormatoFile.intero(intestazione.split(" ")[1])
                .filter(numero -> numero >= 1 && numero <= RegoleTorneo.NUMERO_GIRONI)
                .orElseThrow(() -> new TorneoException(
                        "\"%s\" non valido: i gironi vanno da 1 a %d."
                                .formatted(intestazione, RegoleTorneo.NUMERO_GIRONI)));
    }

    private void elaboraContenuto(SezioneFile sezione, String riga) {
        switch (sezione) {
            case GIRONE -> elaboraSquadra(riga);
            case SPAREGGI -> elaboraSpareggi(riga);
            case TIEBREAK -> elaboraTieBreak(riga);
        }
    }

    private void elaboraSquadra(String riga) {
        String[] campi = FormatoFile.campi(riga);
        if (campi.length != CAMPI_SQUADRA || campi[0].contains("<")) {
            return;
        }
        squadrePerGirone.get(gironeCorrente - 1).add(new Squadra(
                campi[0],
                gironeCorrente,
                interoObbligatorio(campi[1], riga),
                interoObbligatorio(campi[2], riga),
                interoObbligatorio(campi[3], riga)));
    }

    private static int interoObbligatorio(String testo, String riga) {
        return FormatoFile.intero(testo).orElseThrow(() -> new TorneoException(
                "\"%s\" non è un numero intero, nella riga: %s".formatted(testo, riga)));
    }

    /** Finché la riga non contiene un numero per ogni spareggio, i risultati sono considerati assenti. */
    private void elaboraSpareggi(String riga) {
        String[] valori = riga.replaceAll("[;<>]", "").trim().split("\\s+");
        List<Integer> codici = Arrays.stream(valori)
                .map(FormatoFile::intero)
                .flatMap(Optional::stream)
                .toList();
        if (valori.length != RegoleTorneo.NUMERO_SPAREGGI || codici.size() != valori.length) {
            return;
        }
        esitiSpareggi = codici.stream().map(LettoreFileTorneo::esito).toList();
    }

    private static EsitoSpareggio esito(int codice) {
        return EsitoSpareggio.daCodice(codice).orElseThrow(() -> new TorneoException(
                "risultato spareggio %d non valido: usa 1 (vince la seconda) o 2 (vince la terza)."
                        .formatted(codice)));
    }

    private void elaboraTieBreak(String riga) {
        String[] campi = FormatoFile.campi(riga);
        if (campi.length == CAMPI_TIEBREAK) {
            FormatoFile.intero(campi[1])
                    .ifPresent(risposta -> risposteTieBreak.put(campi[0], risposta));
        }
    }
}
