package com.fanyang.tankworld.model;

public class CollisionRules {
    public boolean canMoveIntoWall(boolean isWallPresent) {
        return !isWallPresent;
    }

    public boolean bulletShouldDisappearOnWallHit(boolean hitsWall) {
        return hitsWall;
    }

    public boolean bulletShouldDisappearOnTankHit(boolean hitsTank) {
        return hitsTank;
    }
}
