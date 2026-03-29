package com.fanyang.tankworld.model;

public class GameStateMachine {
    public enum State {
        MENU,
        PLAYING,
        GAME_OVER
    }

    private State currentState = State.MENU;

    public State getCurrentState() {
        return currentState;
    }

    public void startGame() {
        currentState = State.PLAYING;
    }

    public void playerDestroyed() {
        currentState = State.GAME_OVER;
    }

    public void restart() {
        currentState = State.PLAYING;
    }

    public void returnToMenu() {
        currentState = State.MENU;
    }
}
