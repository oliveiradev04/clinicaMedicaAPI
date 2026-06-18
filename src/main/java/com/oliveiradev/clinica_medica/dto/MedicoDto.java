package com.oliveiradev.clinica_medica.dto;

import com.oliveiradev.clinica_medica.entity.Especialidade;

public record MedicoDto(

        String nome,

        String crm,

        String telefone,

        String email,

        Especialidade especialidade
) {
}
