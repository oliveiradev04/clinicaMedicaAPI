package com.oliveiradev.clinica_medica.controller;

import com.oliveiradev.clinica_medica.dto.MedicoDto;
import com.oliveiradev.clinica_medica.entity.Medico;
import com.oliveiradev.clinica_medica.service.MedicoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/medico")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Medico> listar() {
        return medicoService.listar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Medico buscarPorId(@PathVariable(value = "id") Long id) {
        return medicoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medico criar(@RequestBody MedicoDto dto) {
        return medicoService.criar(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable(value = "id") Long id) {
        medicoService.deletar(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Medico atualizar(@PathVariable(value = "id") Long id, @RequestBody MedicoDto dto) {
        return medicoService.atualizar(id, dto);
    }
}

