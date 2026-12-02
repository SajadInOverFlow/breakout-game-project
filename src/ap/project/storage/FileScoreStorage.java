package ap.project.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Keeps the record in a text file, so it survives closing the program. */
public class FileScoreStorage implements HighScoreStorage {

    private final Path file;

    public FileScoreStorage(String fileName) {
        this.file = Paths.get(fileName);
    }

    @Override
    public int loadHighScore() {
        if (!Files.exists(file)) {
            return 0; // no record has been saved yet
        }
        try {
            String text = new String(Files.readAllBytes(file), StandardCharsets.UTF_8).trim();
            return Integer.parseInt(text);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        try {
            Files.write(file, String.valueOf(score).getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.err.println("Could not save the record: " + e.getMessage());
        }
    }

    @Override
    public String getName() {
        return "File";
    }
}
