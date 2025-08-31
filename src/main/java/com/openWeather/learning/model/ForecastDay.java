package com.openWeather.learning.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ForecastDay {
    private String date;

    @JsonProperty("date_epoch")
    private long dateEpoch;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public long getDateEpoch() {
        return dateEpoch;
    }

    public void setDateEpoch(long dateEpoch) {
        this.dateEpoch = dateEpoch;
    }

    public Day getDay() {
        return day;
    }

    public void setDay(Day day) {
        this.day = day;
    }

    public Astro getAstro() {
        return astro;
    }

    public void setAstro(Astro astro) {
        this.astro = astro;
    }

    public List<Hour> getHour() {
        return hour;
    }

    public void setHour(List<Hour> hour) {
        this.hour = hour;
    }

    private Day day;
    private Astro astro;
    private List<Hour> hour;
}
