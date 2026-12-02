package ap.project.storage;

public class SwitchableScoreStorage implements HighScoreStorage {

    private final HighScoreStorage first;
    private final HighScoreStorage second;
    private volatile HighScoreStorage active;

    public SwitchableScoreStorage(HighScoreStorage first, HighScoreStorage second) {
        this.first = first;
        this.second = second;
        this.active = first;
    }

    public void switchStorage() {
        if (active == first) {
            active = second;
        } else {
            active = first;
        }
    }

    @Override
    public int loadHighScore() {
        return active.loadHighScore();
    }

    @Override
    public void saveHighScore(int score) {
        active.saveHighScore(score);
    }

    @Override
    public String getName() {
        return active.getName();
    }
}
