package com.example.nws_weather_mvc.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * DTO for the NWS Points API response.
 * We only map the fields we need (gridId, gridX, gridY).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PointsResponse {

    private PointsProperties properties;

    public PointsProperties getProperties() {
        return properties;
    }

    public void setProperties(PointsProperties properties) {
        this.properties = properties;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PointsProperties {
        private String gridId;
        private Integer gridX;
        private Integer gridY;

        public String getGridId() {
            return gridId;
        }

        public void setGridId(String gridId) {
            this.gridId = gridId;
        }

        public Integer getGridX() {
            return gridX;
        }

        public void setGridX(Integer gridX) {
            this.gridX = gridX;
        }

        public Integer getGridY() {
            return gridY;
        }

        public void setGridY(Integer gridY) {
            this.gridY = gridY;
        }
    }
}

