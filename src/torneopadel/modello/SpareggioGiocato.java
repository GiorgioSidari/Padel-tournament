package torneopadel.modello;

/** Uno spareggio di cui si conosce l'esito. */
public record SpareggioGiocato(Spareggio spareggio, EsitoSpareggio esito) {

    public Squadra vincente() {
        return switch (esito) {
            case VINCE_SECONDA -> spareggio.seconda();
            case VINCE_TERZA -> spareggio.terza();
        };
    }

    public Squadra perdente() {
        return switch (esito) {
            case VINCE_SECONDA -> spareggio.terza();
            case VINCE_TERZA -> spareggio.seconda();
        };
    }
}
