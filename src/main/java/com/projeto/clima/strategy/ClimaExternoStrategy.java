package com.projeto.clima.strategy;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.projeto.clima.client.OpenWeatherClient;
import com.projeto.clima.model.dto.ClimaDTO;
import com.projeto.clima.model.dto.OpenWeatherResponseDTO;
import com.projeto.clima.model.entity.Clima;
import com.projeto.clima.repository.ClimaRepository;

@Service

public class ClimaExternoStrategy implements ClimaStrategy {

    @Autowired
    private OpenWeatherClient client;
    @Autowired
    private ClimaRepository repository;

    @Value("${openweather.api-key}")
    private String apiKey;

    @Override
    public boolean suporta(String cidade) {
        return true;
    }

    @Override
    public ClimaDTO consultar(String cidade) {
        OpenWeatherResponseDTO resposta = client.buscarClimaPorCidade(cidade, apiKey, "metric", "pt_br");

        Clima clima = new Clima();
        clima.setCidade(cidade);
        clima.setTemperatura(resposta.getMain().getTemp());
        clima.setSensacaoTermica(resposta.getMain().getFeelsLike());
        clima.setUmidade(resposta.getMain().getHumidity());
        clima.setDescricao(resposta.getWeather().get(0).getDescricao());
        clima.setConsultadoEm(LocalDateTime.now());

        repository.save(clima);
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