package com.projeto.clima.strategy;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.model.entity.Clima;
import com.projeto.clima.repository.ClimaRepository;

@Service
public class ClimaLocalStrategy implements ClimaStrategy {

    @Autowired
    private ClimaRepository repository;
    private static final int HORAS_CACHE_VALIDO = 2;

    @Override
    public boolean suporta(String cidade) {
        return repository.findFirstByCidadeIgnoreCaseOrderByConsultadoEmDesc(cidade)
                .filter(c -> c.getConsultadoEm().isAfter(LocalDateTime.now().minusHours(HORAS_CACHE_VALIDO)))
                .isPresent();
    }

    @Override
    public ClimaDTO consultar(String cidade) {
        Clima clima = repository.findFirstByCidadeIgnoreCaseOrderByConsultadoEmDesc(cidade).get();
        return converterParaDTO(clima);
    }

    private ClimaDTO converterParaDTO(Clima clima) {
    ClimaDTO dto = new ClimaDTO();
    dto.setCidade(clima.getCidade());
    dto.setTemperatura(clima.getTemperatura());
    dto.setDescricao(clima.getDescricao());
    dto.setSensacaoTermica(clima.getSensacaoTermica());
    dto.setUmidade(clima.getUmidade());
    return dto;
}
}