package javaprojects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreHistoryTest {


    @TempDir
    Path tempDir;

    @Test
    void testFileCreation() {

        Path file = tempDir.resolve("scores.txt");
        ScoreHistory history = new ScoreHistory(file.toString());

        assertFalse(Files.exists(file));
        assertTrue(history.saveScore(6));
        assertTrue(Files.exists(file));
    }

    @Test
    void testScoreContent() throws IOException {

        Path file = tempDir.resolve("scores.txt");
        ScoreHistory history = new ScoreHistory(file.toString());
        assertTrue(history.saveScore(10));
        String content = Files.readString(file).trim();
        assertTrue(content.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2} \\| Final day: 10"));
    }

    @Test
    void testMultipleScores() throws IOException {

        Path file = tempDir.resolve("scores.txt");
        ScoreHistory history = new ScoreHistory(file.toString());

        assertTrue(history.saveScore(6));
        assertTrue(history.saveScore(12));

        List<String> scores = Files.readAllLines(file);

        assertEquals(2, scores.size());
        assertTrue(scores.get(0).endsWith("Final day: 6"));
        assertTrue(scores.get(1).endsWith("Final day: 12"));
    }

    @Test
    void testInvalidFilePath() {

        Path file = tempDir.resolve("missing/scores.txt");
        ScoreHistory history = new ScoreHistory(file.toString());

        assertFalse(history.saveScore(6));
    }
    
}
