package com.mipymes.sistema_contable.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/asientos")
public class AsientoContableController {

    @GetMapping
    public String healthCheck() {
        return "API Sistema Contable funcionando correctamente";
    }
}