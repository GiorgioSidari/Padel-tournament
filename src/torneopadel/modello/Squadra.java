package torneopadel.modello;

/** Una squadra con i risultati ottenuti nel proprio girone. */
public record Squadra(String nome, int girone, int vittorie, int diffSet, int diffGame) {
}
