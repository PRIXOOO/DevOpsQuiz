package devopsquiz;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreManagerTest {

    @Test
    void persistsScoresAcrossInstances(@TempDir Path tempDir) throws IOException {
        Path scoresFile = tempDir.resolve("scores.txt");
        LocalDateTime firstDate = LocalDateTime.of(2026, 12, 1, 10, 0);
        LocalDateTime secondDate = firstDate.plusMinutes(5);
        ScoreManager writer = new ScoreManager(scoresFile);
        writer.saveScore("Élodie", 6, firstDate);
        writer.saveScore("Sam", 9, secondDate);

        ScoreManager reader = new ScoreManager(scoresFile);
        List<ScoreManager.ScoreEntry> history = reader.loadScores();

        assertEquals(List.of("Élodie", "Sam"), history.stream().map(ScoreManager.ScoreEntry::getPlayerName).toList());
        assertEquals(List.of(6, 9), history.stream().map(ScoreManager.ScoreEntry::getScore).toList());
        assertEquals(List.of(firstDate, secondDate), history.stream().map(ScoreManager.ScoreEntry::getDate).toList());
        assertEquals(List.of("Sam"), reader.getTopScores(1).stream().map(ScoreManager.ScoreEntry::getPlayerName).toList());
    }
}
