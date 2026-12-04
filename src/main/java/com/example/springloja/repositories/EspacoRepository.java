package com.example.springloja.repositories;

import com.example.springloja.entities.Espaco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspacoRepository extends JpaRepository<Espaco, Long> {
    List<Espaco> findByNomeContainingIgnoreCase(String nome);
   //List<Produto> findByPrecoLessThanEqual(Double preco);
}
