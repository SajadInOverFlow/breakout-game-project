# Breakout Game Project

Advanced Programming course project, University of Tehran.

Java 11, ACM library (`lib/acm.jar`) and Swing.

## Run

```sh
make run
```

## Controls

| Key | Action |
|---|---|
| ← → | Move the paddle |
| Space | Launch the ball |
| P | Pause and continue |
| R | Restart (the record is kept) |

## Structure

| Package | Contents |
|---|---|
| `model` | Game state and rules: `Paddle`, `Ball`, `Brick`, `BrickGrid`, `GameState`, `GameConfig`. No graphics. |
| `view` | `GameCanvas`: draws the model, no game logic |
| `controller` | `GameEngine` (60 Hz loop and state machine), `CollisionResolver`, `InputState` |
| `storage` | `HighScoreStorage` interface and `InMemoryScoreStorage` |
