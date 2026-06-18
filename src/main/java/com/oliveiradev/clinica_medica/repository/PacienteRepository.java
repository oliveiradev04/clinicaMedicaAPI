package com.oliveiradev.clinica_medica.repository;

import com.oliveiradev.clinica_medica.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}
