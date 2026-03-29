package com.fanyang.tankworld.model;

public class ScoreSystem {
    private int score;

    public void registerEnemyDestroyed() {
        score += 100;
    }

    public int getScore() {
        return score;
    }
}
