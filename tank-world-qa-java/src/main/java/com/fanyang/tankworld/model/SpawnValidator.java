package com.fanyang.tankworld.model;

public class SpawnValidator {
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;

    public SpawnValidator(int minX, int maxX, int minY, int maxY) {
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
    }

    public boolean isValid(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
}
