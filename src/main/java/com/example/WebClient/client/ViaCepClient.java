package com.example.WebClient.client;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;

@Component
public class ViaCepClient {
    private final WebClient webClient;
    private final WebClient webClient2;

    public ViaCepClient(@Qualifier("externalApiWebClient1") WebClient externalApiWebClient, @Qualifier("") WebClient webClient2) {
        this.webClient = externalApiWebClient;
        this.webClient2 = webClient2;
    }

    public JsonNode buscarCep(String cep) {
        return webClient.get()
                .uri("/ws/{cep}/json/", cep)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();
    }
}
