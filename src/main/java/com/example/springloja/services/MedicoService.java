package com.example.springloja.services;

import com.example.springloja.entities.Medico;
import com.example.springloja.repositories.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository repository;

    public List<Medico> listarTodas() {
        return repository.findAll();
    }

    public void salvar(Medico Medico) {
        repository.save(Medico);
    }

    public void atualizar(Medico medico){
        repository.save(medico);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }




    public Medico buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }
}


