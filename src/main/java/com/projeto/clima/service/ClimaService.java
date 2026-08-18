package com.projeto.clima.service;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.model.dto.ClimaInputDTO;
import com.projeto.clima.model.entity.Clima;
import com.projeto.clima.repository.ClimaRepository;
import com.projeto.clima.strategy.ClimaExternoStrategy;
import com.projeto.clima.strategy.ClimaLocalStrategy;

@Service
public class ClimaService {

    @Autowired
    private ClimaLocalStrategy climaLocalStrategy;
    @Autowired
    private ClimaExternoStrategy climaExternoStrategy;
    @Autowired
    private ClimaRepository repository;

    public ClimaDTO buscarClimaPorCidade(String cidade) {
        if (climaLocalStrategy.suporta(cidade)) {
            return climaLocalStrategy.consultar(cidade);
        }
        return climaExternoStrategy.consultar(cidade);
    }

    public ClimaDTO inserirClima(ClimaInputDTO dto) {
        if (repository.existsByCidadeIgnoreCase(dto.getCidade())) {
            throw new IllegalStateException(
                    "Já existe um registro de clima para essa cidade. Se quiser alterar algo use PUT");
        }

        Clima clima = new Clima();
        clima.setCidade(dto.getCidade());
        clima.setTemperatura(dto.getTemperatura());
        clima.setDescricao(dto.getDescricao());
        clima.setSensacaoTermica(dto.getSensacaoTermica());
        clima.setUmidade(dto.getUmidade());
        clima.setConsultadoEm(LocalDateTime.now());

        repository.save(clima);
        return converterParaDTO(clima);
    }

    public ClimaDTO atualizarClima(String cidade, ClimaInputDTO dto) {
        Clima clima = repository.findFirstByCidadeIgnoreCaseOrderByConsultadoEmDesc(cidade)
                .orElseThrow(() -> new NoSuchElementException(
                        "Nenhum registro encontro para a cidade: " + cidade));

        clima.setTemperatura(dto.getTemperatura());
        clima.setDescricao(dto.getDescricao());
        clima.setSensacaoTermica(dto.getSensacaoTermica());
        clima.setUmidade(dto.getUmidade());
        clima.setConsultadoEm(LocalDateTime.now());

        repository.save(clima);
        return converterParaDTO(clima);
    }

    public void deletarClima(String cidade) {
        if (!repository.existsByCidadeIgnoreCase(cidade)) {
            throw new NoSuchElementException(
                    "Nenhum registro encontrado para a cidade:" + cidade);
        }

        repository.deleteByCidadeIgnoreCase(cidade);
    }

    private ClimaDTO converterParaDTO(Clima clima) {
        ClimaDTO dto = new ClimaDTO();
        dto.setId(clima.getId());
        dto.setCidade(clima.getCidade());
        dto.setTemperatura(clima.getTemperatura());
        dto.setDescricao(clima.getDescricao());
        dto.setSensacaoTermica(clima.getSensacaoTermica());
        dto.setUmidade(clima.getUmidade());
        return dto;

    }
}