package com.example.springloja.repositories;

import com.example.springloja.entities.Palestrante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PalestranteRepository extends JpaRepository<Palestrante, Long> {
    List<Palestrante> findByNomeContainingIgnoreCase(String nome);
    //List<Produto> findByPrecoLessThanEqual(Double preco);
}
