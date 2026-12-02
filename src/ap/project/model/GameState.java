package ap.project.model;

/** The states of the game. Exactly one is active at a time. */
public enum GameState {
    READY,
    RUNNING,
    PAUSED,
    GAME_OVER,
    VICTORY
}
