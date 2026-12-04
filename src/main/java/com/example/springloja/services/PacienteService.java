package com.example.springloja.services;

import com.example.springloja.dto.PacienteDTO;
import com.example.springloja.entities.Paciente;
import com.example.springloja.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repository;

    @Autowired
    private StorageService storageService;

    public List<PacienteDTO> listarTodos() {
        return repository.findAll().stream().map(PacienteDTO::new).toList();
    }

    public void salvar(Paciente paciente) {
        repository.save(paciente);
    }

    @Transactional
    public Paciente atualizar(Long id, Paciente dadosAtualizados) {
        Paciente pacienteExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        pacienteExistente.setNome(dadosAtualizados.getNome());
        pacienteExistente.setDataNascimento(dadosAtualizados.getDataNascimento());


        return repository.save(pacienteExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }


    public PacienteDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(PacienteDTO::new).findFirst().orElse(null);
    }
}
