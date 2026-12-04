package com.example.springloja.services;

import com.example.springloja.dto.ConsultaDTO;
import com.example.springloja.entities.Consulta;
import com.example.springloja.repositories.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository repository;

    @Autowired
    private StorageService storageService;

    public List<ConsultaDTO> listarTodos() {
        return repository.findAll().stream().map(ConsultaDTO::new).toList();
    }

    public void salvar(Consulta consulta) {
        repository.save(consulta);
    }

    @Transactional
    public Consulta atualizar(Long id, Consulta dadosAtualizados) {
        Consulta consultaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        consultaExistente.setData(dadosAtualizados.getData());
        consultaExistente.setValor(dadosAtualizados.getValor());
        consultaExistente.setMedico(dadosAtualizados.getMedico());
        consultaExistente.setPaciente(dadosAtualizados.getPaciente());

        return repository.save(consultaExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public ConsultaDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(ConsultaDTO::new).findFirst().orElse(null);
    }
}
