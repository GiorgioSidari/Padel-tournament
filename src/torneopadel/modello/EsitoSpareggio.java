package torneopadel.modello;

import java.util.Optional;

/** Esito di uno spareggio tra una seconda e una terza classificata. */
public enum EsitoSpareggio {
    VINCE_SECONDA, VINCE_TERZA;

    /** Converte il codice usato nel file: 1 = vince la seconda, 2 = vince la terza. */
    public static Optional<EsitoSpareggio> daCodice(int codice) {
        return switch (codice) {
            case 1 -> Optional.of(VINCE_SECONDA);
            case 2 -> Optional.of(VINCE_TERZA);
            default -> Optional.empty();
        };
    }
}
