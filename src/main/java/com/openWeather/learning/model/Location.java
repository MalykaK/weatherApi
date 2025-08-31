package com.openWeather.learning.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;

@AllArgsConstructor

@JsonIgnoreProperties(ignoreUnknown = true)
public class Location {
    @JsonProperty
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public String getTz_id() {
        return tz_id;
    }

    public void setTz_id(String tz_id) {
        this.tz_id = tz_id;
    }

    public long getLocaltime_epoch() {
        return localtime_epoch;
    }

    public void setLocaltime_epoch(long localtime_epoch) {
        this.localtime_epoch = localtime_epoch;
    }

    public String getLocaltime() {
        return localtime;
    }

    public void setLocaltime(String localtime) {
        this.localtime = localtime;
    }

    @JsonProperty
    private String region;
    @JsonProperty
    private String country;
    @JsonProperty
    private double lat;
    @JsonProperty
    private double lon;
    @JsonProperty
    private String tz_id;
    @JsonProperty
    private long localtime_epoch;
    @JsonProperty
    private String localtime;
}
