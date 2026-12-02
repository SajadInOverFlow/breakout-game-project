package ap.project.storage;

/** Keeps the record in memory. It is lost when the program closes. */
public class InMemoryScoreStorage implements HighScoreStorage {

    private int highScore;

    @Override
    public int loadHighScore() {
        return highScore;
    }

    @Override
    public void saveHighScore(int score) {
        highScore = score;
    }

    @Override
    public String getName() {
        return "Memory";
    }
}
