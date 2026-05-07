package com.weatherapi.client;

import com.weatherapi.dto.OpenWeatherResponseDTO;
import com.weatherapi.exception.CidadeNaoEncontradaException;
import com.weatherapi.exception.WeatherApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Component
public class OpenWeatherMapClient {

    private static final Logger log = LoggerFactory.getLogger(OpenWeatherMapClient.class);

    private final RestTemplate restTemplate;

    @Value("${openweathermap.api.key}")
    private String apiKey;

    @Value("${openweathermap.api.url}")
    private String apiUrl;

    public OpenWeatherMapClient() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Busca dados climáticos da cidade informada.
     *
     * @param cidade nome da cidade (ex: "São Paulo")
     * @return resposta bruta da OpenWeatherMap
     * @throws CidadeNaoEncontradaException se a cidade não for localizada (HTTP 404)
     * @throws WeatherApiException          em caso de falha de comunicação ou erro inesperado
     */
    public OpenWeatherResponseDTO buscarClimaPorCidade(String cidade) {
        URI uri = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("q", cidade)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")   // Celsius
                .queryParam("lang", "pt_br")     // descrições em português
                .build()
                .encode()
                .toUri();

        log.info("Consultando clima para cidade: {}", cidade);

        try {
            ResponseEntity<OpenWeatherResponseDTO> response =
                    restTemplate.getForEntity(uri, OpenWeatherResponseDTO.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            }

            throw new WeatherApiException("Resposta inesperada da API de clima.");

        } catch (HttpClientErrorException.NotFound ex) {
            throw new CidadeNaoEncontradaException(cidade);

        } catch (HttpClientErrorException.Unauthorized ex) {
            log.error("Chave de API inválida ou não autorizada.");
            throw new WeatherApiException("Chave de API inválida. Verifique a configuração em application.properties.");

        } catch (HttpClientErrorException ex) {
            log.error("Erro HTTP ao consultar OpenWeatherMap: {}", ex.getStatusCode());
            throw new WeatherApiException("Erro ao consultar serviço climático: " + ex.getMessage());

        } catch (ResourceAccessException ex) {
            log.error("Falha de conexão com OpenWeatherMap: {}", ex.getMessage());
            throw new WeatherApiException("Não foi possível conectar ao serviço de clima. Verifique sua conexão.");

        } catch (Exception ex) {
            log.error("Erro inesperado ao buscar clima: {}", ex.getMessage());
            throw new WeatherApiException("Falha inesperada ao consultar a API de clima.");
        }
    }
}
