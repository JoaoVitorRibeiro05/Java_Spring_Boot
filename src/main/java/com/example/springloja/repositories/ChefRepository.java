package com.example.springloja.repositories;

import com.example.springloja.entities.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChefRepository extends JpaRepository<Chef, Long> {
    List<Chef> findByNomeContainingIgnoreCase(String nome);
}

