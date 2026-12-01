package ap.project.controller;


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
}