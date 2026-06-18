package com.oliveiradev.clinica_medica.repository;

import com.oliveiradev.clinica_medica.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConsultaRepository extends JpaRepository<Consulta, Integer> {
}
