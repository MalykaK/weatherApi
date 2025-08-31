package com.openWeather.learning.service;


import com.openWeather.learning.config.Config;
import com.openWeather.learning.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class WeatherService {
    @Autowired
    Config config;
    RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getWeatherDetails(String q) {
        String url = String.format("%s?key=%s&q=%s", config.getUrl(), config.getKey(), q);
        var weatherResponse = restTemplate.getForObject(url, WeatherResponse.class);
        return weatherResponse;
    }

    public List<SunriseSunsetDay> getSunriseSunsetTime(int days, String q) {
        String url = String.format("%s?key=%s&days=%s&q=%s", config.getForecastUrl(), config.getKey(), days, q);
        var forecastResponse = restTemplate.getForObject(url, WeatherResponse.class);
        List<SunriseSunsetDay> sunriseSunsetDayList = new ArrayList<>();
        SunriseSunsetDay sunriseSunsetDay = new SunriseSunsetDay();
        for (int i = 0; i <= 2; i++) {
            String date = forecastResponse.getForecast().getForecastday().get(i).getDate();
            String sunrise = forecastResponse.getForecast().getForecastday().get(i).getAstro().getSunrise();
            String sunset = forecastResponse.getForecast().getForecastday().get(i).getAstro().getSunset();
            System.out.println("Date :" + date + " Sunrise: " + sunrise + " Sunset: " + sunset);
            sunriseSunsetDay.setDate(date);
            sunriseSunsetDay.setSunset(sunset);
            sunriseSunsetDay.setSunrise(sunrise);
            sunriseSunsetDayList.add(sunriseSunsetDay);
        }

        return sunriseSunsetDayList;

    }

    public List<HottestHour> getHottestHour(int days, String q) {
        String url = String.format("%s?key=%s&days=%s&q=%s", config.getForecastUrl(), config.getKey(), days, q);
        var forecastResponse = restTemplate.getForObject(url, WeatherResponse.class);
        List<HottestHour> hottestHourList = new ArrayList<>();
        for (int i = 0; i <= 2; i++) {
            List<Hour> hourList = forecastResponse.getForecast().getForecastday().get(i).getHour();
            Hour hour = Collections.max(hourList, Comparator.comparingDouble(Hour::getTempC));
            HottestHour hottestHour = new HottestHour();
            hottestHour.setTime(hour.getTime());
            hottestHour.setTempC(hour.getTempC());
            hottestHourList.add(hottestHour);
        }
        return hottestHourList;
    }

    // Find the days it is going to rain and return a response with date and
    //another field "carryUmbrella" : true/false based on the weather api response
    public List<RainEvaluation> getRainEvaluation(int days, String q) {
        String url = String.format("%s?key=%s&days=%s&q=%s", config.getForecastUrl(), config.getKey(), days, q);
        var forecastResponse = restTemplate.getForObject(url, WeatherResponse.class);
        List<RainEvaluation> rainEvaluationList = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            RainEvaluation rainEvaluation = new RainEvaluation();
            int chanceOfRain = forecastResponse.getForecast().getForecastday().get(i).getDay().getDailyChanceOfRain();
            Boolean result = checkToCarryUmbrella(chanceOfRain);
            String date = forecastResponse.getForecast().getForecastday().get(i).getDate();
            rainEvaluation.setDate(date);
            rainEvaluation.setCarryUmbrella(result);
            rainEvaluationList.add(rainEvaluation);
        }
        return rainEvaluationList;
    }

    public Boolean checkToCarryUmbrella(int chanceOfRain) {
        if (chanceOfRain == 0) {
            return false;
        } else
            return true;
    }
    //From the weather API’s hourly forecast for the next 3 days, prepare a list of dates
    // and hours when stargazing is possible.
    // Stargazing is considered possible only if it is nighttime
    // and cloud cover is less than or equal to 20

    public List<StarGazing> starGazing(int days, String q) {
        String foreCasturl = String.format("%s?key=%s&days=%s&q=%s", config.getForecastUrl(), config.getKey(), days, q);
        var forecastResponse = restTemplate.getForObject(foreCasturl, WeatherResponse.class);
        List<StarGazing> starGazingList = new ArrayList<>();

        for (int i = 0; i < days; i++) {
            StarGazing starGazing = new StarGazing();
            String time = forecastResponse.getForecast().getForecastday().get(i).getHour().get(i).getTime();
            String sunrise = forecastResponse.getForecast().getForecastday().get(i).getAstro().getSunrise();
            String sunset = forecastResponse.getForecast().getForecastday().get(i).getAstro().getSunset();
            int cloud = forecastResponse.getForecast().getForecastday().get(i).getHour().get(i).getCloud();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime dateTime = LocalDateTime.parse(time,formatter);
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
            LocalTime sunriseTime = LocalTime.parse(sunrise,timeFormatter);
            LocalTime sunsetTime = LocalTime.parse(sunset,timeFormatter);
            LocalTime currentTime = dateTime.toLocalTime();
            Boolean result = starGazingIsPossible(currentTime, sunriseTime, sunsetTime, cloud);
            starGazing.setTime(String.valueOf(result));
            starGazingList.add(starGazing);

        }
        return starGazingList;
    }

    public Boolean starGazingIsPossible(LocalTime currentTime, LocalTime sunriseTime, LocalTime sunsetTime, int cloud) {
       Boolean isDark = currentTime.isAfter(sunsetTime) || currentTime.isBefore(sunriseTime);
       return isDark && cloud<=20;

    }
}