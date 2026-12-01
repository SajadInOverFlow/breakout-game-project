package ap.project.controller;

import java.util.concurrent.atomic.AtomicBoolean;



public class InputState {

    private volatile boolean leftHeld;
    private volatile boolean rightHeld;
    private boolean pauseKeyDown;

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

    private final AtomicBoolean launchRequested = new AtomicBoolean();
    private final AtomicBoolean pauseRequested = new AtomicBoolean();
    private final AtomicBoolean restartRequested = new AtomicBoolean();

    public void requestRestart() {
        restartRequested.set(true);
    }

    public boolean consumeRestartRequest() {
        return restartRequested.getAndSet(false);
    }


    public void requestLaunch() {
        launchRequested.set(true);
    }

    public boolean consumeLaunchRequest() {
        return launchRequested.getAndSet(false);
    }

    public boolean consumePauseRequest() {
        return pauseRequested.getAndSet(false);
    }

    public void pressPause() {
        if (!pauseKeyDown) {
            pauseKeyDown = true;
            pauseRequested.set(true);
        }
    }

    public void releasePause() {
       pauseKeyDown = false;
    }

}