package com.andela.smartbear.candolp.spoken_time.utils;

import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;

public class SpokenTimeInputStringConverter {


    public SpokenTimeHourMinutes convert(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            throw new IllegalArgumentException("Time string cannot be null or empty");
        }

        String[] parts = splitTimeString(timeString.trim());
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid time format. Expected formats: hour:minutes, hour-minutes, hour/minutes");
        }

        try {
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);
            validateTime(hour, minute);
            return new SpokenTimeHourMinutes(hour, minute);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Hour and minute must be valid numbers");
        }
    }

    private String[] splitTimeString(String timeString) {
        return timeString.split("[:/-]");
    }

    private void validateTime(int hour, int minute) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be between 0 and 23");
        }
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be between 0 and 59");
        }
    }

}
