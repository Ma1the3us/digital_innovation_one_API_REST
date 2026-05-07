package com.weatherapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados climáticos da cidade consultada")
public record WeatherResponseDTO(

        @Schema(description = "Nome da cidade", example = "São Paulo")
        @JsonProperty("cidade")
        String cidade,

        @Schema(description = "Temperatura atual em graus Celsius", example = "22.5")
        @JsonProperty("temperatura")
        double temperatura,

        @Schema(description = "Descrição textual do clima", example = "céu limpo")
        @JsonProperty("descricao")
        String descricao,

        @Schema(description = "Umidade relativa do ar em %", example = "68")
        @JsonProperty("umidade")
        int umidade,

        @Schema(description = "Sensação térmica em graus Celsius", example = "21.3")
        @JsonProperty("sensacao_termica")
        double sensacaoTermica,

        @Schema(description = "Velocidade do vento em m/s", example = "3.2")
        @JsonProperty("vento_ms")
        double ventoMs,

        @Schema(description = "País da cidade", example = "BR")
        @JsonProperty("pais")
        String pais
) {}
