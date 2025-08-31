package com.openWeather.learning.model;

public class RainEvaluation {
    private String date;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Boolean getCarryUmbrella() {
        return carryUmbrella;
    }

    public void setCarryUmbrella(Boolean carryUmbrella) {
        this.carryUmbrella = carryUmbrella;
    }

    private Boolean carryUmbrella;
}
