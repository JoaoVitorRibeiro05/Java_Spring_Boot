package com.example.springloja.dto;

import com.example.springloja.entities.Espaco;

public record EspacoDTO(
        Long id,
        String nome,
        String endereco,
        String capacidade,
        String foto
) {
    public EspacoDTO(Espaco e){
        this(e.getId(), e.getNome(), e.getEndereco(), e.getCapacidade(),e.getFoto());
    }
}

