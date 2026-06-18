package com.oliveiradev.clinica_medica.controller;

import com.oliveiradev.clinica_medica.dto.PacienteDto;
import com.oliveiradev.clinica_medica.entity.Paciente;
import com.oliveiradev.clinica_medica.service.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/paciente")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Paciente> listar() {
        return pacienteService.listar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Paciente buscarPorId(@PathVariable(value = "id") Long id) {
        return pacienteService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente criar(@RequestBody PacienteDto dto) {
        return pacienteService.criar(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable(value = "id") Long id) {
        pacienteService.deletar(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Paciente atualizar(@PathVariable(value = "id") Long id, @RequestBody PacienteDto dto) {
        return pacienteService.atualizar(id, dto);
    }
}
