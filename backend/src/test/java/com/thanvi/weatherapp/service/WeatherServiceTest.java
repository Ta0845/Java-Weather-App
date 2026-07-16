package com.thanvi.weatherapp.service;

import com.thanvi.weatherapp.dto.WeatherResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeatherServiceTest {

    @Test
    void shouldCreateWeatherResponseFromValidInput() {
        WeatherResponse response = new WeatherResponse(
                "London",
                "GB",
                21.4,
                22.1,
                18.0,
                24.0,
                "Clouds",
                "overcast clouds",
                65,
                4.2,
                "04d",
                "metric"
        );

        assertNotNull(response);
        assertEquals("London", response.getCity());
        assertEquals("Clouds", response.getCondition());
        assertEquals("metric", response.getUnit());
    }
}
