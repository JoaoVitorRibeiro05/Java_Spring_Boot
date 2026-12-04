package com.example.springloja.repositories;

import com.example.springloja.entities.Cozinha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CozinhaRepository extends JpaRepository<Cozinha, Long> {
    List<Cozinha> findByNomeContainingIgnoreCase(String nome);
    //List<Produto> findByPrecoLessThanEqual(Double preco);
}
