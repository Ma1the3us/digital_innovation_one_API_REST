package com.weatherapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Mapeamento da resposta bruta da OpenWeatherMap API.
 * Campos não mapeados são ignorados propositalmente.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record OpenWeatherResponseDTO(

        @JsonProperty("name")
        String name,

        @JsonProperty("main")
        Main main,

        @JsonProperty("weather")
        List<Weather> weather,

        @JsonProperty("wind")
        Wind wind,

        @JsonProperty("sys")
        Sys sys
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Main(
            @JsonProperty("temp") double temp,
            @JsonProperty("feels_like") double feelsLike,
            @JsonProperty("humidity") int humidity
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Weather(
            @JsonProperty("description") String description
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Wind(
            @JsonProperty("speed") double speed
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Sys(
            @JsonProperty("country") String country
    ) {}
}
