package com.yuewie.microservicebeta.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Beta", description = "API de test pour vérifier le fonctionnement")
public class BetaController {

    @Operation(summary = "Test de connectivité", description = "Renvoie un simple message de confirmation")
    @ApiResponse(responseCode = "200", description = "Le service fonctionne correctement")
    @GetMapping("/beta")
    public String checkStatus() {
        return "ca marche";
    }
}