package com.example.WebClient.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;

import java.time.Instant;
import java.util.Map;

@Component
public class ExternalApiTokenManager {

    private final WebClient webClient;

    public ExternalApiTokenManager(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    private String token;
    private Instant expiresAt;


    public synchronized String getToken() {
        if (token == null || isExpired()) {
            login();
        }

        return token;
    }

    private boolean isExpired() {
        return expiresAt == null || Instant.now().isAfter(expiresAt.minusSeconds(30));
    }

    private void login() {
        webClient.get()
                .uri("https://auth.externa.com/")
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        JsonNode postResponse = webClient.post()
                .uri("https://auth.externa.com/login")
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        this.token = postResponse.path("access_token").asText();
        this.expiresAt = Instant.now().plusSeconds(
                postResponse.path("expires_in").asLong(3600)
        );
    }

    public synchronized void invalidate() {
        this.token = null;
        this.expiresAt = null;
    }

}
