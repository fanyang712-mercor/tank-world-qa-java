package com.fanyang.tankworld;

import com.fanyang.tankworld.model.ScoreSystem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreSystemTest {

    @Test
    void shouldAdd100PointsPerEnemyDestroyed() {
        ScoreSystem scoreSystem = new ScoreSystem();

        scoreSystem.registerEnemyDestroyed();
        scoreSystem.registerEnemyDestroyed();

        assertEquals(200, scoreSystem.getScore());
    }
}
