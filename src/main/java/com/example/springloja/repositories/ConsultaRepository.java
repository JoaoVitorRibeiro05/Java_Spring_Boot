package com.example.springloja.repositories;

import com.example.springloja.entities.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
//    List<Produto> findByNomeContainingIgnoreCase(String nome);
//    List<Produto> findByPrecoLessThanEqual(Double preco);
}
