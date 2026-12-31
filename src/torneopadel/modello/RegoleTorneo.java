package torneopadel.modello;

/** Costanti che definiscono il formato del torneo. */
public final class RegoleTorneo {

    public static final int NUMERO_GIRONI = 8;
    public static final int SQUADRE_PER_GIRONE = 4;

    /** Ogni girone porta agli spareggi una seconda e una terza classificata. */
    public static final int NUMERO_SPAREGGI = NUMERO_GIRONI;

    private RegoleTorneo() {
    }
}
