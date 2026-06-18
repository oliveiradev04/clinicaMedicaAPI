package com.oliveiradev.clinica_medica.dto;

import java.time.LocalDate;

public record PacienteDto(

        String nome,

        String cpf,

        String email,

        LocalDate dataNascimento
) {
}
