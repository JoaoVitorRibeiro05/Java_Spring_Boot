package com.example.springloja.services;

import com.example.springloja.entities.Cozinha;
import com.example.springloja.repositories.CozinhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CozinhaService {

    @Autowired
    private CozinhaRepository repository;

    public List<Cozinha> listarTodas() {
        return repository.findAll();
    }

    public void salvar(Cozinha cozinha) {
        repository.save(cozinha);
    }

    public void atualizar(Cozinha cozinha){
        repository.save(cozinha);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public Cozinha buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }
}


