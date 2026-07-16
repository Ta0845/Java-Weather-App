package com.thanvi.weatherapp.controller;

import com.thanvi.weatherapp.dto.WeatherResponse;
import com.thanvi.weatherapp.service.WeatherService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/weather")
@CrossOrigin(origins = "*")
@Validated
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/current")
    public ResponseEntity<WeatherResponse> getCurrentWeather(
            @RequestParam @NotBlank String city,
            @RequestParam(defaultValue = "metric") String unit) {
        return ResponseEntity.ok(weatherService.getCurrentWeather(city, unit));
    }
}
