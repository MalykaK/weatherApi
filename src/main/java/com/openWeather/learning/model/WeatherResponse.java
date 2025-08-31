package com.openWeather.learning.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true) // ignore extra fields
public class WeatherResponse {
        private Location location;
        private Current current;
        private Forecast forecast;

        public Location getLocation() {
                return location;
        }

        public void setLocation(Location location) {
                this.location = location;
        }

        public Current getCurrent() {
                return current;
        }

        public void setCurrent(Current current) {
                this.current = current;
        }

        public Forecast getForecast() {
                return forecast;
        }

        public void setForecast(Forecast forecast) {
                this.forecast = forecast;
        }
}