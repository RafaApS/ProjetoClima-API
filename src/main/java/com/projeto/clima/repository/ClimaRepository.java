package com.projeto.clima.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.clima.model.entity.Clima;

import jakarta.transaction.Transactional;

public interface ClimaRepository extends JpaRepository<Clima, Long> {

    Optional<Clima> findFirstByCidadeIgnoreCaseOrderByConsultadoEmDesc(String cidade);

    boolean existsByCidadeIgnoreCase(String cidade);

    @Transactional
    void deleteByCidadeIgnoreCase(String cidade);
}