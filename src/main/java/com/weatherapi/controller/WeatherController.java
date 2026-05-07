package com.weatherapi.controller;

import com.weatherapi.dto.ErrorResponseDTO;
import com.weatherapi.dto.WeatherResponseDTO;
import com.weatherapi.service.WeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Clima", description = "Endpoints para consulta de informações climáticas")
@RestController
@RequestMapping("/api/clima")
@Validated
@CrossOrigin(origins = "*")   // permite chamadas do frontend estático
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Operation(
            summary = "Consultar clima de uma cidade",
            description = "Retorna temperatura, descrição, umidade e outras informações climáticas da cidade informada."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dados climáticos retornados com sucesso",
                    content = @Content(schema = @Schema(implementation = WeatherResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Parâmetro inválido ou ausente",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Cidade não encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "502", description = "Falha na comunicação com a API de clima",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    @GetMapping
    public ResponseEntity<WeatherResponseDTO> consultarClima(
            @Parameter(description = "Nome da cidade a consultar", example = "São Paulo", required = true)
            @RequestParam("cidade")
            @NotBlank(message = "O nome da cidade não pode estar vazio.")
            @Size(min = 2, max = 100, message = "O nome da cidade deve ter entre 2 e 100 caracteres.")
            String cidade
    ) {
        WeatherResponseDTO response = weatherService.obterClima(cidade);
        return ResponseEntity.ok(response);
    }
}
