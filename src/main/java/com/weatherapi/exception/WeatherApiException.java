package com.weatherapi.exception;

public class WeatherApiException extends RuntimeException {
    public WeatherApiException(String mensagem) {
        super(mensagem);
    }

    public WeatherApiException(String mensagem, Throwable cause) {
        super(mensagem, cause);
    }
}
