package com.fanyang.tankworld.model;

public class TankState {
    private final int maxHp;
    private int currentHp;

    public TankState(int maxHp) {
        if (maxHp <= 0) {
            throw new IllegalArgumentException("maxHp must be positive");
        }
        this.maxHp = maxHp;
        this.currentHp = maxHp;
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("damage cannot be negative");
        }
        currentHp = Math.max(0, currentHp - amount);
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public boolean isDestroyed() {
        return currentHp == 0;
    }

    public double getHealthRatio() {
        return (double) currentHp / maxHp;
    }
}
