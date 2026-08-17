package com.projeto.clima.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.projeto.clima.model.dto.OpenWeatherResponseDTO;

@FeignClient(name = "openweather", url = "https://api.openweathermap.org/data/2.5")

public interface OpenWeatherClient {

    @GetMapping("/weather")
    OpenWeatherResponseDTO buscarClimaPorCidade(
            @RequestParam("q") String cidade,
            @RequestParam("appid") String apiKey,
            @RequestParam("units") String units,
            @RequestParam("lang") String lang);

}