package com.andela.smartbear.candolp.spoken_time.utils;

import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class SpokenTimeInputStringConverter {


    public SpokenTimeHourMinutes convert(String timeString) {
        if (timeString == null || timeString.trim().isEmpty()) {
            throw new IllegalArgumentException("Time string cannot be null or empty");
        }

        try {
            String normalizedTime = timeString.trim().replace("-", ":").replace("/", ":");
            LocalTime time = LocalTime.parse(normalizedTime, DateTimeFormatter.ofPattern("H:m"));
            return new SpokenTimeHourMinutes(time.getHour(), time.getMinute());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid time format. Expected formats: hour:minutes, hour-minutes, hour/minutes");
        }
    }


}
