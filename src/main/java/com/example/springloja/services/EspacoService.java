package com.example.springloja.services;

import com.example.springloja.dto.EspacoDTO;
import com.example.springloja.entities.Espaco;
import com.example.springloja.repositories.EspacoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class EspacoService {

    @Autowired
    private EspacoRepository repository;

    @Autowired
    private StorageService storageService;

    public List<EspacoDTO> listarTodos() {
        return repository.findAll().stream().map(EspacoDTO::new).toList();
    }

    public void salvar(Espaco espaco) {
        repository.save(espaco);
    }

    @Transactional
    public Espaco atualizar(Long id, Espaco dadosAtualizados, MultipartFile novaFoto) {
        Espaco espacoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        espacoExistente.setNome(dadosAtualizados.getNome());
        espacoExistente.setEndereco(dadosAtualizados.getEndereco());
        espacoExistente.setCapacidade(dadosAtualizados.getCapacidade());

        if (novaFoto != null && !novaFoto.isEmpty()) {
            if (espacoExistente.getFoto() != null) {
                storageService.deletarArquivo(espacoExistente.getFoto());
            }

            String novoCaminho = storageService.salvarArquivo(novaFoto);
            espacoExistente.setFoto(novoCaminho);
        }


        return repository.save(espacoExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public EspacoDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(EspacoDTO::new).findFirst().orElse(null);
    }
}
