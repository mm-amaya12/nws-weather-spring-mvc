package com.example.nws_weather_mvc.service;

import com.example.nws_weather_mvc.dto.ForecastResponse;
import com.example.nws_weather_mvc.dto.PointsResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Service responsible for communicating with the National Weather Service API.
 *
 * Two-step process:
 * 1) /points/{lat},{lon} -> returns gridId/gridX/gridY
 * 2) /gridpoints/{gridId}/{gridX},{gridY}/forecast -> returns forecast periods
 */
@Service
public class NwsWeatherService {

    private static final String POINTS_URL =
            "https://api.weather.gov/points/{lat},{lon}";

    private static final String FORECAST_URL =
            "https://api.weather.gov/gridpoints/{office}/{gridX},{gridY}/forecast";

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Creates headers required by NWS (notably User-Agent).
     */
    private HttpEntity<Void> buildRequestEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "michelle-Weather-App (michelle@example.com)");
        return new HttpEntity<>(headers);
    }

    /**
     * Calls the Points API and returns parsed grid information.
     */
    public PointsResponse getPoints(double latitude, double longitude) {
        ResponseEntity<PointsResponse> response = restTemplate.exchange(
                POINTS_URL,
                HttpMethod.GET,
                buildRequestEntity(),
                PointsResponse.class,
                latitude,
                longitude
        );
        return response.getBody();
    }

    /**
     * Calls the Forecast API for a given office/grid coordinate and returns parsed forecast periods.
     */
    public ForecastResponse getForecast(String office, int gridX, int gridY) {
        ResponseEntity<ForecastResponse> response = restTemplate.exchange(
                FORECAST_URL,
                HttpMethod.GET,
                buildRequestEntity(),
                ForecastResponse.class,
                office,
                gridX,
                gridY
        );
        return response.getBody();
    }
}


