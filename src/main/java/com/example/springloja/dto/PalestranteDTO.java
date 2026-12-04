package com.example.springloja.dto;

import com.example.springloja.entities.Palestrante;

import java.time.LocalDate;

public record PalestranteDTO(
        Long id,
        String nome,
        String email,
        LocalDate dataNascimento,
        String foto
) {
    public PalestranteDTO(Palestrante p){
        this(p.getId(), p.getNome(), p.getEmail(), p.getDataNascimento(), p.getFoto());
    }
}

