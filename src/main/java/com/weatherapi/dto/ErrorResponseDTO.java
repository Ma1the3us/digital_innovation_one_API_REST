package com.weatherapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Resposta de erro padronizada")
public record ErrorResponseDTO(

        @Schema(description = "Código HTTP do erro", example = "404")
        @JsonProperty("status")
        int status,

        @Schema(description = "Mensagem descritiva do erro")
        @JsonProperty("mensagem")
        String mensagem,

        @Schema(description = "Momento em que o erro ocorreu")
        @JsonProperty("timestamp")
        LocalDateTime timestamp
) {
    public static ErrorResponseDTO of(int status, String mensagem) {
        return new ErrorResponseDTO(status, mensagem, LocalDateTime.now());
    }
}
