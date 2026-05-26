package com.bank.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dto.ContaResponse;
import com.bank.dto.ValorRequest;
import com.bank.service.ContaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/conta")
@Tag(name = "Conta Bancária")
public class ContaController {

    private final ContaService service;

    public ContaController(ContaService service) {
        this.service = service;
    }

    @Operation(
            summary = "Criar conta",
            description = "Cria uma nova conta bancária"
    )
    @PostMapping("/criar")
    public ContaResponse criarConta(
            @RequestBody ValorRequest request) {

        return service.criarConta(request.valor());
    }
}