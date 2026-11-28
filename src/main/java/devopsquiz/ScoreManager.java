package devopsquiz;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScoreManager {
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final String DEFAULT_FILE_PATH = "data/scores.txt";

    private final Path filePath;

    // Constructeur par défaut : lit la variable d'environnement SCORES_FILE (pratique pour Docker), sinon data/scores.txt
    public ScoreManager() {
        this(resolveDefaultPath());
    }

    // Constructeur paramétré : indispensable pour tester proprement dans un fichier temporaire avec JUnit
    public ScoreManager(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("Le chemin du fichier de scores ne peut pas être null.");
        }
        this.filePath = filePath;
    }

    private static Path resolveDefaultPath() {
        String envPath = System.getenv("SCORES_FILE");
        if (envPath != null && !envPath.isBlank()) {
            return Paths.get(envPath.trim());
        }
        return Paths.get(DEFAULT_FILE_PATH);
    }

    public Path getFilePath() {
        return filePath;
    }

    // Sauvegarde avec la date/heure actuelle
    public void saveScore(String playerName, int score) throws IOException {
        saveScore(playerName, score, LocalDateTime.now());
    }

    // Sauvegarde une ligne au format "pseudo;score;date"
    public void saveScore(String playerName, int score, LocalDateTime date) throws IOException {
        validatePlayerName(playerName);
        if (score < 0) {
            throw new IllegalArgumentException("Le score ne peut pas être négatif.");
        }
        if (date == null) {
            throw new IllegalArgumentException("La date ne peut pas être null.");
        }

        Path parent = filePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        String line = playerName.trim() + ";" + score + ";" + date.format(DATE_FORMATTER) + System.lineSeparator();
        Files.writeString(
                filePath,
                line,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    // Charge tout l'historique des scores depuis le fichier
    public List<ScoreEntry> loadScores() throws IOException {
        List<ScoreEntry> scores = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return scores;
        }

        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }
            scores.add(parseLine(line, lineNumber));
        }
        return scores;
    }

    // Retourne les N meilleurs scores triés par score décroissant (puis date la plus récente)
    public List<ScoreEntry> getTopScores(int limit) throws IOException {
        if (limit <= 0) {
            throw new IllegalArgumentException("La limite du classement doit être strictement positive.");
        }

        List<ScoreEntry> scores = loadScores();
        scores.sort(Comparator.comparingInt(ScoreEntry::getScore).reversed()
                .thenComparing(ScoreEntry::getDate, Comparator.reverseOrder()));

        int endIndex = Math.min(limit, scores.size());
        return new ArrayList<>(scores.subList(0, endIndex));
    }

    // Texte prêt à afficher dans le menu console de M1 (#7)
    public String formatTopScores(int limit) throws IOException {
        List<ScoreEntry> topScores = getTopScores(limit);
        if (topScores.isEmpty()) {
            return "Aucun score enregistré pour le moment.";
        }

        StringBuilder sb = new StringBuilder("=== Meilleurs scores ===\n");
        for (int i = 0; i < topScores.size(); i++) {
            ScoreEntry entry = topScores.get(i);
            sb.append(String.format(
                    "%d. %s - %d pts (%s)%n",
                    i + 1,
                    entry.getPlayerName(),
                    entry.getScore(),
                    entry.getFormattedDate()
            ));
        }
        return sb.toString();
    }

    private void validatePlayerName(String playerName) {
        if (playerName == null || playerName.isBlank()) {
            throw new IllegalArgumentException("Le pseudonyme ne peut pas être vide.");
        }
        if (playerName.contains(";") || playerName.contains("\n") || playerName.contains("\r")) {
            throw new IllegalArgumentException("Le pseudonyme contient un caractère interdit (';' ou retour à la ligne).");
        }
    }

    private ScoreEntry parseLine(String line, int lineNumber) throws IOException {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new IOException("Format de score invalide à la ligne " + lineNumber + " : " + line);
        }

        String playerName = parts[0].trim();
        if (playerName.isBlank()) {
            throw new IOException("Pseudonyme vide à la ligne " + lineNumber + ".");
        }

        int score;
        try {
            score = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            throw new IOException("Score numérique invalide à la ligne " + lineNumber + " : " + parts[1], e);
        }
        if (score < 0) {
            throw new IOException("Score négatif invalide à la ligne " + lineNumber + " : " + score);
        }

        LocalDateTime date;
        try {
            date = LocalDateTime.parse(parts[2].trim(), DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IOException("Date invalide à la ligne " + lineNumber + " : " + parts[2], e);
        }

        return new ScoreEntry(playerName, score, date);
    }

    // Représente une ligne du fichier des scores
    public static class ScoreEntry {
        private final String playerName;
        private final int score;
        private final LocalDateTime date;

        public ScoreEntry(String playerName, int score, LocalDateTime date) {
            this.playerName = playerName;
            this.score = score;
            this.date = date;
        }

        public String getPlayerName() {
            return playerName;
        }

        public int getScore() {
            return score;
        }

        public LocalDateTime getDate() {
            return date;
        }

        public String getFormattedDate() {
            return date.format(DATE_FORMATTER);
        }
    }
}
