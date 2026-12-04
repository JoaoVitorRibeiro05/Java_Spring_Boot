package com.example.springloja.dto;

import com.example.springloja.entities.Prato;

import java.time.LocalDate;

public record PratoDTO(
        Long id,
        String nome,
        Double preco,
        String foto,
        LocalDate dataCadastro,
        ChefDTO chef,
        CozinhaDTO cozinha
) {
    public PratoDTO(Prato p){
        this(p.getId(), p.getNome(), p.getPreco(), p.getFoto(), p.getDataCadastro(), new ChefDTO(p.getChef()),new CozinhaDTO(p.getCozinha()) );
    }
}

