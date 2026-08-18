package com.projeto.clima.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.model.dto.ClimaInputDTO;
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

    @PostMapping
    public ResponseEntity<ClimaDTO> inserir(@RequestBody ClimaInputDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(climaService.inserirClima(dto));
    }

    @PutMapping("/{cidade}")
    public ResponseEntity<ClimaDTO> atualizar(@PathVariable String cidade, @RequestBody ClimaInputDTO dto) {
        return ResponseEntity.ok(climaService.atualizarClima(cidade, dto));
    }

    @DeleteMapping("/{cidade}")
    public ResponseEntity<Void> deletar(@PathVariable String cidade) {
        climaService.deletarClima(cidade);
        return ResponseEntity.noContent().build();
    }
}