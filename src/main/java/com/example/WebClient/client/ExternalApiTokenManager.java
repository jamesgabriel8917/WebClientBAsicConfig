package com.example.WebClient.client;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ExternalApiTokenManager {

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
        // chamada HTTP de login
        this.token = "novo_token";
        this.expiresAt = Instant.now().plusSeconds(3600);
    }
}
