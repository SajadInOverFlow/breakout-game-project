package ap.project.controller;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Keyboard state shared between the key listener thread and the game loop.
 * Arrows are held keys; Space, P and R are one-time requests.
 */
public class InputState {

    private volatile boolean leftHeld;
    private volatile boolean rightHeld;
    private boolean pauseKeyDown;

    private final AtomicBoolean launchRequested = new AtomicBoolean();
    private final AtomicBoolean pauseRequested = new AtomicBoolean();
    private final AtomicBoolean restartRequested = new AtomicBoolean();

    public void setLeftHeld(boolean held) {
        leftHeld = held;
    }

    public boolean isLeftHeld() {
        return leftHeld;
    }

    public void setRightHeld(boolean held) {
        rightHeld = held;
    }

    public boolean isRightHeld() {
        return rightHeld;
    }

    public void requestLaunch() {
        launchRequested.set(true);
    }

    public boolean consumeLaunchRequest() {
        return launchRequested.getAndSet(false);
    }

    /** Counts only the first press, not the repeats while P is held. */
    public void pressPause() {
        if (!pauseKeyDown) {
            pauseKeyDown = true;
            pauseRequested.set(true);
        }
    }

    public void releasePause() {
        pauseKeyDown = false;
    }

    public boolean consumePauseRequest() {
        return pauseRequested.getAndSet(false);
    }

    public void requestRestart() {
        restartRequested.set(true);
    }

    public boolean consumeRestartRequest() {
        return restartRequested.getAndSet(false);
    }
}
