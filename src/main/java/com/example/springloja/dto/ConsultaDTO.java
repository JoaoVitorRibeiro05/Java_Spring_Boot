package com.example.springloja.dto;

import com.example.springloja.entities.Consulta;
import com.example.springloja.entities.Medico;

import java.time.LocalDate;

public record ConsultaDTO(
        Long id,
        LocalDate data,
        Double valor,
        MedicoDTO medico,
        PacienteDTO paciente
) {
    public ConsultaDTO(Consulta c){
        this(c.getId(), c.getData(), c.getValor(), new MedicoDTO(c.getMedico()),new PacienteDTO(c.getPaciente()));
    }
}

