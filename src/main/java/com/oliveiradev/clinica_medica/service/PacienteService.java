package com.oliveiradev.clinica_medica.service;

import com.oliveiradev.clinica_medica.dto.PacienteDto;
import com.oliveiradev.clinica_medica.entity.Paciente;
import com.oliveiradev.clinica_medica.repository.PacienteRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        Optional<Paciente> paciente = pacienteRepository.findById(Math.toIntExact(id));

        if(paciente.isEmpty()) {
            throw new RuntimeException("Paciente não encontrado.");
        }

        return paciente.get();
    }

    public Paciente criar(PacienteDto dto) {
        var paciente = new Paciente();
        BeanUtils.copyProperties(dto, paciente);

        return pacienteRepository.save(paciente);
    }

    public void deletar(Long id) {
        Optional<Paciente> paciente = pacienteRepository.findById(Math.toIntExact(id));

        if(paciente.isEmpty()) {
            throw new RuntimeException("Paciente não encontrado.");
        }

        pacienteRepository.delete(paciente.get());
    }

    public Paciente atualizar(Long id, PacienteDto dto) {
        Optional<Paciente> paciente = pacienteRepository.findById(Math.toIntExact(id));

        if(paciente.isEmpty()) {
            throw new RuntimeException("Paciente não encontrado.");
        }

        var pacienteModel = paciente.get();
        BeanUtils.copyProperties(dto, pacienteModel);
        
        return pacienteRepository.save(pacienteModel);
    }
}
