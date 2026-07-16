package com.thanvi.weatherapp.service;

import com.thanvi.weatherapp.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;
    private final String apiKey;
    private final String baseUrl;

    public WeatherService(@Value("${weather.api.key}") String apiKey,
                          @Value("${weather.api.base-url}") String baseUrl) {
        this.restTemplate = new RestTemplate();
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
    }

    public WeatherResponse getCurrentWeather(String city, String unit) {
        String url = String.format("%s/weather?q=%s&appid=%s&units=%s", baseUrl, city, apiKey, unit);
        WeatherApiResponse apiResponse = restTemplate.getForObject(url, WeatherApiResponse.class);

        if (apiResponse == null || apiResponse.getWeather() == null || apiResponse.getWeather().length == 0) {
            throw new IllegalArgumentException("Weather data could not be found for the requested city.");
        }

        var weather = apiResponse.getWeather()[0];
        var main = apiResponse.getMain();
        return new WeatherResponse(
                apiResponse.getName(),
                apiResponse.getSys().getCountry(),
                main.getTemp(),
                main.getFeelsLike(),
                main.getTempMin(),
                main.getTempMax(),
                weather.getMain(),
                weather.getDescription(),
                main.getHumidity(),
                apiResponse.getWind().getSpeed(),
                weather.getIcon(),
                unit
        );
    }

    private static class WeatherApiResponse {
        private String name;
        private Weather[] weather;
        private Main main;
        private Wind wind;
        private Sys sys;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Weather[] getWeather() { return weather; }
        public void setWeather(Weather[] weather) { this.weather = weather; }
        public Main getMain() { return main; }
        public void setMain(Main main) { this.main = main; }
        public Wind getWind() { return wind; }
        public void setWind(Wind wind) { this.wind = wind; }
        public Sys getSys() { return sys; }
        public void setSys(Sys sys) { this.sys = sys; }
    }

    private static class Weather {
        private String main;
        private String description;
        private String icon;

        public String getMain() { return main; }
        public void setMain(String main) { this.main = main; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
    }

    private static class Main {
        private double temp;
        private double feels_like;
        private double temp_min;
        private double temp_max;
        private int humidity;

        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }
        public double getFeelsLike() { return feels_like; }
        public void setFeelsLike(double feels_like) { this.feels_like = feels_like; }
        public double getTempMin() { return temp_min; }
        public void setTempMin(double temp_min) { this.temp_min = temp_min; }
        public double getTempMax() { return temp_max; }
        public void setTempMax(double temp_max) { this.temp_max = temp_max; }
        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }
    }

    private static class Wind {
        private double speed;

        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }
    }

    private static class Sys {
        private String country;

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }
}
