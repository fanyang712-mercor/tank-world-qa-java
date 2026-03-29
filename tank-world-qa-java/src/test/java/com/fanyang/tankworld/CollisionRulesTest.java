package com.fanyang.tankworld;

import com.fanyang.tankworld.model.CollisionRules;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CollisionRulesTest {

    @Test
    void shouldBlockMovementWhenWallIsPresent() {
        CollisionRules rules = new CollisionRules();

        assertFalse(rules.canMoveIntoWall(true));
    }

    @Test
    void shouldAllowMovementWhenNoWallIsPresent() {
        CollisionRules rules = new CollisionRules();

        assertTrue(rules.canMoveIntoWall(false));
    }

    @Test
    void shouldRemoveBulletOnWallHit() {
        CollisionRules rules = new CollisionRules();

        assertTrue(rules.bulletShouldDisappearOnWallHit(true));
    }

    @Test
    void shouldRemoveBulletOnTankHit() {
        CollisionRules rules = new CollisionRules();

        assertTrue(rules.bulletShouldDisappearOnTankHit(true));
    }
}
