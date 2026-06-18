package com.oliveiradev.clinica_medica.controller;

import com.oliveiradev.clinica_medica.dto.ConsultaDto;
import com.oliveiradev.clinica_medica.entity.Consulta;
import com.oliveiradev.clinica_medica.service.ConsultaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/consulta")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Consulta> listar() {
        return consultaService.listar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Consulta buscarPorId(@PathVariable(value = "id") Long id) {
        return consultaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consulta criar(@RequestBody ConsultaDto dto) {
        return consultaService.criar(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable(value = "id") Long id) {
        consultaService.deletar(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Consulta atualizar(@PathVariable(value = "id") Long id, @RequestBody ConsultaDto dto) {
        return consultaService.atualizar(id, dto);
    }
}
