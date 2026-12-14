package javaprojects;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScoreHistory {

    private String fileName;

    public ScoreHistory(String fileName) {
        this.fileName = fileName;
    }

    public boolean saveScore(int day) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String dateTime = now.format(formatter);

        try (FileWriter writer = new FileWriter(fileName, true)) {

            writer.write(dateTime + " | Final day: " + day + System.lineSeparator());
            return true;

        } catch (IOException e) {

            return false;
        }
    }
}
