package ap.project.storage;

/** Where the record is kept. The game does not depend on how. */
public interface HighScoreStorage {

    int loadHighScore();

    void saveHighScore(int score);
}
