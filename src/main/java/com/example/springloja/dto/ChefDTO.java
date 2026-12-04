package com.example.springloja.dto;

import com.example.springloja.entities.Chef;

public record ChefDTO(
        Long id,
        String nome,
        String foto
) {
    public ChefDTO(Chef c){
        this(c.getId(), c.getNome(),c.getFoto());
    }
}

