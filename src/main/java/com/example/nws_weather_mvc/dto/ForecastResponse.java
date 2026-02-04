package com.example.nws_weather_mvc.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * DTO for the NWS Forecast API response.
 * We map only what we display.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForecastResponse {

    private ForecastProperties properties;

    public ForecastProperties getProperties() {
        return properties;
    }

    public void setProperties(ForecastProperties properties) {
        this.properties = properties;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ForecastProperties {
        private List<Period> periods;

        public List<Period> getPeriods() {
            return periods;
        }

        public void setPeriods(List<Period> periods) {
            this.periods = periods;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Period {
        private String name;
        private Integer temperature;
        private String temperatureUnit;
        private String shortForecast;
        private String detailedForecast;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getTemperature() {
            return temperature;
        }

        public void setTemperature(Integer temperature) {
            this.temperature = temperature;
        }

        public String getTemperatureUnit() {
            return temperatureUnit;
        }

        public void setTemperatureUnit(String temperatureUnit) {
            this.temperatureUnit = temperatureUnit;
        }

        public String getShortForecast() {
            return shortForecast;
        }

        public void setShortForecast(String shortForecast) {
            this.shortForecast = shortForecast;
        }

        public String getDetailedForecast() {
            return detailedForecast;
        }

        public void setDetailedForecast(String detailedForecast) {
            this.detailedForecast = detailedForecast;
        }
    }
}

