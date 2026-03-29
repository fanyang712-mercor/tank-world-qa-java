package com.fanyang.tankworld;

import com.fanyang.tankworld.model.GameStateMachine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameStateMachineTest {

    @Test
    void shouldStartFromMenu() {
        GameStateMachine stateMachine = new GameStateMachine();

        assertEquals(GameStateMachine.State.MENU, stateMachine.getCurrentState());
    }

    @Test
    void shouldEnterPlayingStateWhenGameStarts() {
        GameStateMachine stateMachine = new GameStateMachine();

        stateMachine.startGame();

        assertEquals(GameStateMachine.State.PLAYING, stateMachine.getCurrentState());
    }

    @Test
    void shouldMoveToGameOverWhenPlayerIsDestroyed() {
        GameStateMachine stateMachine = new GameStateMachine();

        stateMachine.startGame();
        stateMachine.playerDestroyed();

        assertEquals(GameStateMachine.State.GAME_OVER, stateMachine.getCurrentState());
    }

    @Test
    void shouldReturnToMenuWhenRequested() {
        GameStateMachine stateMachine = new GameStateMachine();

        stateMachine.startGame();
        stateMachine.returnToMenu();

        assertEquals(GameStateMachine.State.MENU, stateMachine.getCurrentState());
    }
}
