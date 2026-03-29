package com.fanyang.tankworld;

import com.fanyang.tankworld.model.SpawnValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpawnValidatorTest {

    @Test
    void shouldAcceptCoordinatesInsideArena() {
        SpawnValidator validator = new SpawnValidator(0, 1280, 0, 720);

        assertTrue(validator.isValid(640, 360));
    }

    @Test
    void shouldRejectCoordinatesOutsideArena() {
        SpawnValidator validator = new SpawnValidator(0, 1280, 0, 720);

        assertFalse(validator.isValid(1400, 360));
        assertFalse(validator.isValid(640, 800));
    }
}
