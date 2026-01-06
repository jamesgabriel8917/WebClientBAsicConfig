package com.example.WebClient.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;

@Component
public class ViaCepClient {
    private final WebClient webClient;

    public ViaCepClient(WebClient externalApiWebClient) {
        this.webClient = externalApiWebClient;
    }

    public JsonNode buscarCep(String cep) {
        return webClient.get()
                .uri("/ws/{cep}/json/", cep)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();
    }
}
