package com.example.springloja.dto;

import com.example.springloja.entities.Evento;

import java.time.LocalDate;

public record EventoDTO(
        Long id,
        String titulo,
        String descricao,
        LocalDate dataEvento,
        Double preco,
        String vagas,
        String banner,
        String programacao,
        PalestranteDTO palestrante,
        EspacoDTO espaco
) {
    public EventoDTO(Evento e){
        this(e.getId(),e.getTitulo(),e.getDescricao(),e.getDataEvento(),e.getPreco(),
                e.getVagas(),e.getBanner(),e.getProgramacao(),
                new PalestranteDTO(e.getPalestrante()),
                new EspacoDTO(e.getEspaco()));
    }
}

