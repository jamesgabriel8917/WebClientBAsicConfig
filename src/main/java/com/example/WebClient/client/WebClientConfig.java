package com.example.WebClient.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient externalApiWebClient(ExternalApiTokenManager tokenManager) {
        return WebClient.builder()
                .baseUrl("https://viacep.com.br")
                .filter((request, next) -> {
                    ClientRequest authorized = ClientRequest.from(request)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenManager.getToken())
                            .build();
                    return next.exchange(authorized);
                })
                .build();
    }

    //Exemplo de adicao de 2
    @Bean
    public WebClient externalApiWebClient2(ExternalApiTokenManager tokenManager) {
        return WebClient.builder()
                .baseUrl("https://viacep.com.br")
                .filter((request, next) -> {
                    ClientRequest authorized = ClientRequest.from(request)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + tokenManager.getToken())
                            .build();
                    return next.exchange(authorized);
                })
                .build();
    }
}
