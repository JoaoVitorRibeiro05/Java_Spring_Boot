package com.example.springloja.dto;

import com.example.springloja.entities.Cozinha;

public record CozinhaDTO(
        Long id,
        String nome
) {
    public CozinhaDTO(Cozinha c){
        this(c.getId(), c.getNome());
    }
}

