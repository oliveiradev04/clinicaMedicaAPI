package com.oliveiradev.clinica_medica.service;

import com.oliveiradev.clinica_medica.dto.ConsultaDto;
import com.oliveiradev.clinica_medica.entity.Consulta;
import com.oliveiradev.clinica_medica.repository.ConsultaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public List<Consulta> listar() {
        return consultaRepository.findAll();
    }

    public Consulta buscarPorId(Long id) {
        Optional<Consulta> consulta = consultaRepository.findById(Math.toIntExact(id));

        if(consulta.isEmpty()) {
            throw new RuntimeException("Consulta não encontrada.");
        }

        return consulta.get();
    }

    public Consulta criar(ConsultaDto dto) {
        var consulta = new Consulta();
        BeanUtils.copyProperties(dto, consulta);

        return consultaRepository.save(consulta);
    }

    public void deletar(Long id) {
        Optional<Consulta> consulta = consultaRepository.findById(Math.toIntExact(id));

        if(consulta.isEmpty()) {
            throw new RuntimeException("Consulta não encontrada.");
        }

        consultaRepository.delete(consulta.get());
    }

    public Consulta atualizar(Long id, ConsultaDto dto) {
        Optional<Consulta> consulta = consultaRepository.findById(Math.toIntExact(id));

        if(consulta.isEmpty()) {
            throw new RuntimeException("Consulta não encontrada.");
        }

        var consultaModel = consulta.get();
        BeanUtils.copyProperties(dto, consultaModel);

        return consultaRepository.save(consultaModel);
    }
}
