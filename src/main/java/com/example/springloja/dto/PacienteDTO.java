package com.example.springloja.dto;

import com.example.springloja.entities.Paciente;

import java.time.LocalDate;

public record PacienteDTO(
        Long id,
        String nome,
        LocalDate dataNascimento
) {
    public PacienteDTO(Paciente p){
        this(p.getId(), p.getNome(),p.getDataNascimento());
    }
}

