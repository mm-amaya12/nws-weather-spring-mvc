# National Weather Service Forecast App (Spring MVC)

## Overview
This is a Spring MVC web application that retrieves and displays official weather forecasts
from the National Weather Service (NWS) API. Users enter a latitude and longitude, and the
application returns forecast data for the corresponding location.

## How It Works
The application uses a two-step API integration process required by the NWS:
1. Calls the NWS Points API to determine the forecast grid location.
2. Uses the grid information to retrieve forecast data from the NWS Forecast API.

The response data is parsed and displayed using server-side rendering with Thymeleaf.

## Technologies Used
- Java
- Spring Boot (Spring MVC)
- Thymeleaf
- REST APIs
- Jackson (JSON parsing)
- Jakarta Bean Validation
- HTML and CSS

## Features
- Latitude and longitude input validation
- Multi-step REST API integration
- Clean MVC architecture (Controller, Service, DTO)
- Error handling for invalid input or API failures
- Server-side rendered forecast results

## How to Run Locally
1. Clone the repository
2. Navigate to the project directory
3. Run the application using:
   ```bash
   ./mvnw spring-boot:run
