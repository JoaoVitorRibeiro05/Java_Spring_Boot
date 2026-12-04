package com.example.springloja.dto;

import com.example.springloja.entities.Medico;

public record MedicoDTO(
        Long id,
        String nome,
        String crm
) {
    public MedicoDTO(Medico m){
        this(m.getId(), m.getNome(), m.getCrm());
    }
}

