package com.oliveiradev.clinica_medica.service;

import com.oliveiradev.clinica_medica.dto.EspecialidadeDto;
import com.oliveiradev.clinica_medica.entity.Especialidade;
import com.oliveiradev.clinica_medica.repository.EspecialidadeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EspecialidadeService {

    private final EspecialidadeRepository especialidadeRepository;

    public EspecialidadeService(EspecialidadeRepository especialidadeRepository) {
        this.especialidadeRepository = especialidadeRepository;
    }

    public List<Especialidade> listar() {
        return especialidadeRepository.findAll();
    }

    public Especialidade buscarPorId(Long id) {
        Optional<Especialidade> especialidade = especialidadeRepository.findById(Math.toIntExact(id));

        if(especialidade.isEmpty()) {
            throw new RuntimeException("Especialidade não encontrada.");
        }

        return especialidade.get();
    }

    public Especialidade criar(EspecialidadeDto dto) {
        var especialidade = new Especialidade();
        BeanUtils.copyProperties(dto, especialidade);

        return especialidadeRepository.save(especialidade);
    }

    public void deletar(Long id) {
        Optional<Especialidade> especialidade = especialidadeRepository.findById(Math.toIntExact(id));

        if(especialidade.isEmpty()) {
            throw new RuntimeException("Especialidade não encontrada.");
        }

        especialidadeRepository.delete(especialidade.get());
    }

    public Especialidade atualizar(Long id, EspecialidadeDto dto) {
        Optional<Especialidade> especialidade = especialidadeRepository.findById(Math.toIntExact(id));

        if(especialidade.isEmpty()) {
            throw new RuntimeException("Especialidade não encontrada.");
        }

        var especialidadeModel = especialidade.get();
        BeanUtils.copyProperties(dto, especialidadeModel);

        return especialidadeRepository.save(especialidadeModel);
    }
}
