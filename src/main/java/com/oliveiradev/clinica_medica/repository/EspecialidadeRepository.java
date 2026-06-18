package com.oliveiradev.clinica_medica.repository;

import com.oliveiradev.clinica_medica.entity.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EspecialidadeRepository extends JpaRepository<Especialidade, Integer> {
}
