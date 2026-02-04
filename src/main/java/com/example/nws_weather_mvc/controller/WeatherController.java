package com.example.nws_weather_mvc.controller;

import com.example.nws_weather_mvc.model.WeatherForm;
import com.example.nws_weather_mvc.service.NwsWeatherService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Handles page routing and form submissions for the MVC application.
 */
@Controller
public class WeatherController {

    private final NwsWeatherService nwsWeatherService;

    public WeatherController(NwsWeatherService nwsWeatherService) {
        this.nwsWeatherService = nwsWeatherService;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("weatherForm", new WeatherForm());
        return "index";
    }

    /**
     * Handles the form submission and calls the NWS Points API.
     */
    @PostMapping("/forecast")
public String handleForecastRequest(
        @Valid WeatherForm weatherForm,
        BindingResult bindingResult,
        Model model
) {
    if (bindingResult.hasErrors()) {
        return "index";
    }

    // 1) Call Points API to get grid info
    var points = nwsWeatherService.getPoints(
            weatherForm.getLatitude(),
            weatherForm.getLongitude()
    );

    if (points == null || points.getProperties() == null) {
        model.addAttribute("errorMessage", "Could not retrieve grid info from NWS.");
        return "error";
    }

    String office = points.getProperties().getGridId();
    Integer gridX = points.getProperties().getGridX();
    Integer gridY = points.getProperties().getGridY();

    if (office == null || gridX == null || gridY == null) {
        model.addAttribute("errorMessage", "NWS response missing grid coordinates.");
        return "error";
    }

    // 2) Call Forecast API using grid info
    var forecast = nwsWeatherService.getForecast(office, gridX, gridY);

    if (forecast == null || forecast.getProperties() == null || forecast.getProperties().getPeriods() == null) {
        model.addAttribute("errorMessage", "Could not retrieve forecast from NWS.");
        return "error";
    }

    model.addAttribute("office", office);
    model.addAttribute("gridX", gridX);
    model.addAttribute("gridY", gridY);
    model.addAttribute("periods", forecast.getProperties().getPeriods());

    return "forecast";
}

}
