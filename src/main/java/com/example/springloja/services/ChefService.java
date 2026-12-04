package com.example.springloja.services;

import com.example.springloja.dto.ChefDTO;
import com.example.springloja.entities.Chef;
import com.example.springloja.repositories.ChefRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ChefService {

    @Autowired
    private ChefRepository repository;

    @Autowired
    private StorageService storageService;

    public List<ChefDTO> listarTodos() {
        return repository.findAll().stream().map(ChefDTO::new).toList();
    }

    public void salvar(Chef chefe) {
        repository.save(chefe);
    }

    @Transactional
    public Chef atualizar(Long id, Chef dadosAtualizados, MultipartFile novaFoto) {
        Chef chefeExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        chefeExistente.setNome(dadosAtualizados.getNome());
        //chefeExistente.setFoto(dadosAtualizados.getFoto());
        ;

        if (novaFoto != null && !novaFoto.isEmpty()) {
            if (chefeExistente.getFoto() != null) {
                storageService.deletarArquivo(chefeExistente.getFoto());
            }

            String novoCaminho = storageService.salvarArquivo(novaFoto);
            chefeExistente.setFoto(novoCaminho);
        }


        return repository.save(chefeExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public ChefDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(ChefDTO::new).findFirst().orElse(null);
    }
}
