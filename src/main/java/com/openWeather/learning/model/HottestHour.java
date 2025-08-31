package com.openWeather.learning.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class HottestHour {
    @JsonProperty
    private String time;

    public double getTempC() {
        return tempC;
    }

    public void setTempC(double tempC) {
        this.tempC = tempC;
    }

    @JsonProperty
    private double tempC;

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
