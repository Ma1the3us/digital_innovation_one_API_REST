package com.weatherapi.service;

import com.weatherapi.client.OpenWeatherMapClient;
import com.weatherapi.dto.OpenWeatherResponseDTO;
import com.weatherapi.dto.WeatherResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    private static final Logger log = LoggerFactory.getLogger(WeatherService.class);

    private final OpenWeatherMapClient weatherClient;

    public WeatherService(OpenWeatherMapClient weatherClient) {
        this.weatherClient = weatherClient;
    }

    /**
     * Obtém e transforma os dados climáticos da cidade informada.
     *
     * @param cidade nome da cidade
     * @return {@link WeatherResponseDTO} com os dados formatados
     */
    public WeatherResponseDTO obterClima(String cidade) {
        log.info("Processando requisição de clima para: {}", cidade);

        OpenWeatherResponseDTO raw = weatherClient.buscarClimaPorCidade(cidade);

        String descricao = (raw.weather() != null && !raw.weather().isEmpty())
                ? capitalizar(raw.weather().get(0).description())
                : "Sem descrição";

        String pais = (raw.sys() != null) ? raw.sys().country() : "";

        double vento = (raw.wind() != null) ? raw.wind().speed() : 0.0;

        return new WeatherResponseDTO(
                raw.name(),
                arredondar(raw.main().temp()),
                descricao,
                raw.main().humidity(),
                arredondar(raw.main().feelsLike()),
                arredondar(vento),
                pais
        );
    }

    // -------------------------------------------------------
    // Helpers
    // -------------------------------------------------------

    private double arredondar(double valor) {
        return Math.round(valor * 10.0) / 10.0;
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isBlank()) return texto;
        return Character.toUpperCase(texto.charAt(0)) + texto.substring(1).toLowerCase();
    }
}
