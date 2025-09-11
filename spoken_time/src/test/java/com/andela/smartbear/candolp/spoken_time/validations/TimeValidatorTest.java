package com.andela.smartbear.candolp.spoken_time.validations;

import static org.junit.jupiter.api.Assertions.*;

import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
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
    void testValidSpokenHourTImeFormat() {
        assertTrue(timeValidator.isValidTime(new SpokenTimeHourMinutes(13,45)));
        assertTrue(timeValidator.isValidTime(new SpokenTimeHourMinutes(9,30)));
        assertTrue(timeValidator.isValidTime(new SpokenTimeHourMinutes(0,0)));
    }

    @Test
    void testInvalidTimeFormat() {
        assertFalse(timeValidator.isValidTime(25,0));
        assertFalse(timeValidator.isValidTime(12,60));
        assertFalse(timeValidator.isValidTime(122,-2));
        assertFalse(timeValidator.isValidTime(-12,2));
        assertFalse(timeValidator.isValidTime(-12,-2));
        assertFalse(timeValidator.isValidTime(new SpokenTimeHourMinutes(-12,60)));
        assertFalse(timeValidator.isValidTime(new SpokenTimeHourMinutes(34,60)));
        assertFalse(timeValidator.isValidTime(new SpokenTimeHourMinutes(122,2)));
    }

}