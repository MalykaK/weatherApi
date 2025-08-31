package com.openWeather.learning.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StarGazing {
    @JsonProperty
    private String time;

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
