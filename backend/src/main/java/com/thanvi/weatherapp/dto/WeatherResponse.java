package com.thanvi.weatherapp.dto;

public class WeatherResponse {
    private String city;
    private String country;
    private double temperature;
    private double feelsLike;
    private double minimumTemperature;
    private double maximumTemperature;
    private String condition;
    private String description;
    private int humidity;
    private double windSpeed;
    private String iconCode;
    private String unit;

    public WeatherResponse() {
    }

    public WeatherResponse(String city, String country, double temperature, double feelsLike,
                           double minimumTemperature, double maximumTemperature, String condition,
                           String description, int humidity, double windSpeed, String iconCode, String unit) {
        this.city = city;
        this.country = country;
        this.temperature = temperature;
        this.feelsLike = feelsLike;
        this.minimumTemperature = minimumTemperature;
        this.maximumTemperature = maximumTemperature;
        this.condition = condition;
        this.description = description;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.iconCode = iconCode;
        this.unit = unit;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public double getFeelsLike() { return feelsLike; }
    public void setFeelsLike(double feelsLike) { this.feelsLike = feelsLike; }
    public double getMinimumTemperature() { return minimumTemperature; }
    public void setMinimumTemperature(double minimumTemperature) { this.minimumTemperature = minimumTemperature; }
    public double getMaximumTemperature() { return maximumTemperature; }
    public void setMaximumTemperature(double maximumTemperature) { this.maximumTemperature = maximumTemperature; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }
    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }
    public String getIconCode() { return iconCode; }
    public void setIconCode(String iconCode) { this.iconCode = iconCode; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}
