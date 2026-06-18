package com.oliveiradev.clinica_medica.repository;

import com.oliveiradev.clinica_medica.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MedicoRepository extends JpaRepository<Medico, Integer> {
}
