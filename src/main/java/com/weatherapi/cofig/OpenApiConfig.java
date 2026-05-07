package com.weatherapi.cofig;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Weather API")
                        .version("1.0.0")
                        .description("API REST para consulta de informações climáticas via OpenWeatherMap.")
                        .contact(new Contact()
                                .name("Weather API")
                                .email("contato@weatherapi.com"))
                        .license(new License()
                                .name("MIT License")));
    }
}
