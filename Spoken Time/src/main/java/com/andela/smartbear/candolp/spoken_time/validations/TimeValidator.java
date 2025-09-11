package com.andela.smartbear.candolp.spoken_time.validations;

import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;

/**
 * Validates time components (hours and minutes) to ensure they fall within acceptable ranges.
 * Hours must be between 0-23 and minutes must be between 0-59.
 */
public class TimeValidator {

    private static final int MIN_HOUR = 0;
    private static final int MAX_HOUR = 23;
    private static final int MIN_MINUTE = 0;
    private static final int MAX_MINUTE = 59;

    /**
     * Checks if the given hour is valid (between 0 and 23).
     *
     * @param hour The hour value to validate
     * @return true if the hour is valid, false otherwise
     */
    private boolean isValidHour(int hour) {
        return hour >= MIN_HOUR && hour <= MAX_HOUR;
    }

    /**
     * Checks if the given minute is valid (between 0 and 59).
     *
     * @param minute The minute value to validate
     * @return true if the minute is valid, false otherwise
     */
    private boolean isValidMinute(int minute) {
        return minute >= MIN_MINUTE && minute <= MAX_MINUTE;
    }

    /**
     * Validates both hour and minute components of time.
     *
     * @param hour   The hour value to validate (0-23)
     * @param minute The minute value to validate (0-59)
     * @return true if both hour and minute are valid, false otherwise
     */
    public boolean isValidTime(int hour, int minute) {
        return isValidHour(hour) && isValidMinute(minute);
    }


    /**
     * Validates both hour and minute components of time using SpokenTimeHourMinutes object.
     *
     * @param spokenTimeHourMinutes The SpokenTimeHourMinutes object containing hour and minute values to validate
     * @return true if both hour and minute are valid, false otherwise
     */
    public boolean isValidTime(SpokenTimeHourMinutes spokenTimeHourMinutes) {
        return isValidHour(spokenTimeHourMinutes.getHour()) && isValidMinute(spokenTimeHourMinutes.getMinute());
    }

}
