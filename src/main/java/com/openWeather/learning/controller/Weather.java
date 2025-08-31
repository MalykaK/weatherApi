package com.openWeather.learning.controller;

import com.openWeather.learning.model.*;
import com.openWeather.learning.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Weather {
    @Autowired
    private WeatherService weatherService;


    @GetMapping("/weather")
    public WeatherResponse getCurrentForecast(@RequestParam String q) {
        var response = weatherService.getWeatherDetails(q);
        return response;

    }

    @GetMapping("/sunriseSunsetTime")
    public List<SunriseSunsetDay> getSunriseSunsetTime(@RequestParam int days, @RequestParam String q)
    {
        var response = weatherService.getSunriseSunsetTime(days,q);
        return response;
    }

        @GetMapping("/hottestHour")
        public List<HottestHour> getHottestHour(@RequestParam int days, @RequestParam String q){
            var response = weatherService.getHottestHour(days,q);
            return response;
        }

        @GetMapping("/rainEvaluation")
    public List<RainEvaluation> getRainEvaluation(@RequestParam int days, @RequestParam String q){
            var response = weatherService.getRainEvaluation(days, q);
            return response;
        }
    @GetMapping("/starGazing")
    public List<StarGazing> starGazing(@RequestParam int days, @RequestParam String q){
        var response = weatherService.starGazing(days, q);
        return response;
    }
}
