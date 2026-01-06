package com.example.WebClient.service;

import com.example.WebClient.client.ViaCepClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;

import java.util.List;

@Service
public class ViaCepService {

    private final ViaCepClient viaCepClient;


    public ViaCepService(ViaCepClient viaCepClient) {
        this.viaCepClient = viaCepClient;
    }


    public List<String> obterEnderecoBasico(String cep) {
        JsonNode json = viaCepClient.buscarCep(cep);

        if (json == null || json.has("erro")) {
            return List.of();
        }

        return List.of(
                json.path("estado").asText(),
                json.path("regiao").asText(),
                json.path("localidade").asText(),
                json.path("uf").asText()
        );
    }
}
