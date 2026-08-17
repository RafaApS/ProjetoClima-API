package com.projeto.clima.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.service.ClimaService;

@RestController
@RequestMapping("/clima")
public class ClimaController {

    @Autowired
    private ClimaService climaService;

    @GetMapping("/{cidade}")
    public ResponseEntity<ClimaDTO> bucarPorCidade(@PathVariable String cidade) {
        return ResponseEntity.ok(climaService.buscarClimaPorCidade(cidade));
    }
}