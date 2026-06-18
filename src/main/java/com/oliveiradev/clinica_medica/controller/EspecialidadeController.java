package com.oliveiradev.clinica_medica.controller;

import com.oliveiradev.clinica_medica.dto.EspecialidadeDto;
import com.oliveiradev.clinica_medica.entity.Especialidade;
import com.oliveiradev.clinica_medica.service.EspecialidadeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/especialidade")
public class EspecialidadeController {

    private final EspecialidadeService especialidadeService;

    public EspecialidadeController(EspecialidadeService especialidadeService) {
        this.especialidadeService = especialidadeService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Especialidade> listar() {
        return especialidadeService.listar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Especialidade buscarPorId(@PathVariable(value = "id") Long id) {
        return especialidadeService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Especialidade criar(@RequestBody EspecialidadeDto dto) {
        return especialidadeService.criar(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable(value = "id") Long id) {
        especialidadeService.deletar(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Especialidade atualizar(@PathVariable(value = "id") Long id, @RequestBody EspecialidadeDto dto) {
        return especialidadeService.atualizar(id, dto);
    }
}
