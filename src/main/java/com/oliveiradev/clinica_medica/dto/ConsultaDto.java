package com.oliveiradev.clinica_medica.dto;

import com.oliveiradev.clinica_medica.entity.Medico;
import com.oliveiradev.clinica_medica.entity.Paciente;

import java.time.LocalDateTime;

public record ConsultaDto(

    LocalDateTime dataHora,

    String observacao,

    String status,

    Medico medico,

    Paciente paciente
) {
}
