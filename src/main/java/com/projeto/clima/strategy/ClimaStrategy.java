package com.projeto.clima.strategy;

import com.projeto.clima.model.dto.ClimaDTO;

public interface ClimaStrategy {
    boolean suporta(String cidade);

    ClimaDTO consultar(String cidade);

}