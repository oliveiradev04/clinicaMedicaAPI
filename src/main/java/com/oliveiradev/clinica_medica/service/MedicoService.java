package com.oliveiradev.clinica_medica.service;

import com.oliveiradev.clinica_medica.dto.MedicoDto;
import com.oliveiradev.clinica_medica.entity.Medico;
import com.oliveiradev.clinica_medica.repository.MedicoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public Medico buscarPorId(Long id) {
        Optional<Medico> medico = medicoRepository.findById(Math.toIntExact(id));

        if(medico.isEmpty()) {
            throw new RuntimeException("Médico não encontrado");
        }

        return medico.get();
    }

    public Medico criar(MedicoDto dto) {
        var medico = new Medico();
        BeanUtils.copyProperties(dto, medico);

        return medicoRepository.save(medico);
    }

    public void deletar(Long id) {
        Optional<Medico> medico = medicoRepository.findById(Math.toIntExact(id));

        if(medico.isEmpty()) {
            throw new RuntimeException("Médico não encontrado");
        }

        medicoRepository.delete(medico.get());
    }

    public Medico atualizar(Long id, MedicoDto dto) {
        Optional<Medico> medico = medicoRepository.findById(Math.toIntExact(id));

        if(medico.isEmpty()) {
            throw new RuntimeException("Médico não encontrado");
        }

        var medicoModel = medico.get();
        BeanUtils.copyProperties(dto, medicoModel);

        return medicoRepository.save(medicoModel);
    }
}
