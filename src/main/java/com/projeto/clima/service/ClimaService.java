package com.projeto.clima.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.strategy.ClimaExternoStrategy;
import com.projeto.clima.strategy.ClimaLocalStrategy;

/**
 * ClimaService
 */
@Service
public class ClimaService {

    @Autowired
    private ClimaLocalStrategy climaLocalStrategy;
    @Autowired
    private ClimaExternoStrategy climaExternoStrategy;

    public ClimaDTO buscarClimaPorCidade(String cidade) {
        if (climaLocalStrategy.suporta(cidade)) {
            return climaLocalStrategy.consultar(cidade);
        }
        return climaExternoStrategy.consultar(cidade);
    }

    //Adicionar os outros metodos
}