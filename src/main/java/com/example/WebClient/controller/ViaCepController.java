package com.example.WebClient.controller;


import com.example.WebClient.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ViaCepController {

    @Autowired
    ViaCepService viaCepService;

        @GetMapping(value = "/home/{cep}", produces = "application/json;charset=UTF-8")
        public List<String> home(@PathVariable String cep){
            return viaCepService.obterEnderecoBasico(cep);
        }
}
