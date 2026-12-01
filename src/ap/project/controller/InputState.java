package ap.project.controller;

import java.util.concurrent.atomic.AtomicBoolean;



public class InputState {

    private volatile boolean leftHeld;
    private volatile boolean rightHeld;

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

    public void requestLaunch() {
        launchRequested.set(true);
    }

    public boolean consumeLaunchRequest() {
        return launchRequested.getAndSet(false);
    }
}