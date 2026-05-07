# 🌤 Weather API — Spring Boot

API REST para consulta de dados climáticos em tempo real, consumindo o serviço **OpenWeatherMap**.

---

## 📁 Estrutura do Projeto

```
weather-api/
├── pom.xml
├── frontend/
│   └── index.html                          ← Interface web (HTML/CSS/JS)
└── src/main/
    ├── java/com/weatherapi/
    │   ├── WeatherApiApplication.java      ← Entry point
    │   ├── config/
    │   │   └── OpenApiConfig.java          ← Configuração Swagger
    │   ├── controller/
    │   │   └── WeatherController.java      ← Endpoint GET /api/clima
    │   ├── service/
    │   │   └── WeatherService.java         ← Lógica de negócio
    │   ├── client/
    │   │   └── OpenWeatherMapClient.java   ← Comunicação com API externa
    │   ├── dto/
    │   │   ├── WeatherResponseDTO.java     ← Resposta de sucesso
    │   │   ├── ErrorResponseDTO.java       ← Resposta de erro
    │   │   └── OpenWeatherResponseDTO.java ← Mapeamento raw da API
    │   └── exception/
    │       ├── CidadeNaoEncontradaException.java
    │       ├── WeatherApiException.java
    │       └── GlobalExceptionHandler.java
    └── resources/
        └── application.properties
```

---

## 🚀 Como executar

### 1. Obter chave da API

Cadastre-se em [https://home.openweathermap.org/api_keys](https://home.openweathermap.org/api_keys) e gere uma chave gratuita.

### 2. Configurar a chave

Edite `src/main/resources/application.properties`:

```properties
openweathermap.api.key=SUA_CHAVE_AQUI
```

### 3. Executar o projeto

```bash
# Usando Maven Wrapper
./mvnw spring-boot:run

# Ou com Maven instalado
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

### 4. Abrir a interface web

Abra o arquivo `frontend/index.html` diretamente no navegador.

---

## 📡 Endpoints

### `GET /api/clima`

Consulta informações climáticas de uma cidade.

**Parâmetro:**
| Nome   | Tipo   | Obrigatório | Descrição          |
|--------|--------|-------------|---------------------|
| cidade | string | Sim         | Nome da cidade      |

**Exemplo de requisição:**
```
GET http://localhost:8080/api/clima?cidade=São Paulo
```

**Exemplo de resposta (200 OK):**
```json
{
  "cidade": "São Paulo",
  "temperatura": 22.5,
  "descricao": "Céu limpo",
  "umidade": 68,
  "sensacao_termica": 21.3,
  "vento_ms": 3.2,
  "pais": "BR"
}
```

**Resposta de erro (404):**
```json
{
  "status": 404,
  "mensagem": "Cidade não encontrada: CidadeInexistente",
  "timestamp": "2024-08-01T12:00:00"
}
```

---

## 📖 Documentação Swagger

Com a aplicação rodando, acesse:

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

---

## ⚙️ Dependências

| Dependência                              | Finalidade                    |
|------------------------------------------|-------------------------------|
| `spring-boot-starter-web`               | Servidor web / REST           |
| `spring-boot-starter-validation`        | Validação de parâmetros       |
| `springdoc-openapi-starter-webmvc-ui`   | Swagger UI / OpenAPI 3        |
| `lombok`                                | Redução de boilerplate        |

---

## 🛠 Requisitos

- **Java 17+**
- **Maven 3.8+**
- Conexão com a internet (para consumir a OpenWeatherMap)
