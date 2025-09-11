package com.andela.smartbear.candolp.spoken_time.validations;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class TimeValidatorTest {

    private TimeValidator timeValidator;

    @BeforeEach
    void setUp() {
        timeValidator = new TimeValidator();
    }

    @Test
    void testValidTimeFormat() {
        assertTrue(timeValidator.isValidTime(13,45));
        assertTrue(timeValidator.isValidTime(9,30));
        assertTrue(timeValidator.isValidTime(0,0));
        assertTrue(timeValidator.isValidTime(23,59));
    }

    @Test
    void testInvalidTimeFormat() {
        assertFalse(timeValidator.isValidTime(25,0));
        assertFalse(timeValidator.isValidTime(12,60));
        assertFalse(timeValidator.isValidTime(122,-2));
        assertFalse(timeValidator.isValidTime(-12,2));
        assertFalse(timeValidator.isValidTime(-12,-2));
        assertFalse(timeValidator.isValidTime(-12,60));
        assertFalse(timeValidator.isValidTime(12,60));
        assertFalse(timeValidator.isValidTime(122,2));
    }

}