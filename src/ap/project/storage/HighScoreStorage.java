package ap.project.storage;

public interface HighScoreStorage {

    int loadHighScore();

    void saveHighScore(int score);

    String getName();
}
