package com.fanyang.tankworld;

import com.fanyang.tankworld.model.TankState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TankStateTest {

    @Test
    void shouldReduceHealthWhenDamageIsApplied() {
        TankState tank = new TankState(5);

        tank.takeDamage(2);

        assertEquals(3, tank.getCurrentHp());
        assertFalse(tank.isDestroyed());
    }

    @Test
    void shouldNotAllowHealthBelowZero() {
        TankState tank = new TankState(5);

        tank.takeDamage(99);

        assertEquals(0, tank.getCurrentHp());
        assertTrue(tank.isDestroyed());
    }

    @Test
    void shouldCalculateHealthRatioCorrectly() {
        TankState tank = new TankState(5);

        tank.takeDamage(2);

        assertEquals(0.6, tank.getHealthRatio(), 0.0001);
    }
}
