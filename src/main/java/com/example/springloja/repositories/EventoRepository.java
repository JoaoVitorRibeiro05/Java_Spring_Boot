package com.example.springloja.repositories;

import com.example.springloja.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
   // List<Produto> findByNomeContainingIgnoreCase(String nome);
    //List<Produto> findByPrecoLessThanEqual(Double preco);
}
