package com.andela.smartbear.candolp.spoken_time.models;

public class SpokenTimeHourMinutes {
    private int hour;
    private int minute;

    public SpokenTimeHourMinutes(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public String toString() {
        return hour + ":" + minute;
    }
}
