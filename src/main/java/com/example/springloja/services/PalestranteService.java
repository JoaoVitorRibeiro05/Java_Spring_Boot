package com.example.springloja.services;

import com.example.springloja.dto.PalestranteDTO;
import com.example.springloja.entities.Palestrante;
import com.example.springloja.repositories.PalestranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class PalestranteService {

    @Autowired
    private PalestranteRepository repository;

    @Autowired
    private StorageService storageService;

    public List<PalestranteDTO> listarTodos() {
        return repository.findAll().stream().map(PalestranteDTO::new).toList();
    }

    public void salvar(Palestrante palestrante) {
        repository.save(palestrante);
    }

    @Transactional
    public Palestrante atualizar(Long id, Palestrante dadosAtualizados, MultipartFile novaFoto) {
        Palestrante palestranteExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        palestranteExistente.setNome(dadosAtualizados.getNome());
        palestranteExistente.setEmail(dadosAtualizados.getEmail());
        palestranteExistente.setDataNascimento(dadosAtualizados.getDataNascimento());

        if (novaFoto != null && !novaFoto.isEmpty()) {
            if (palestranteExistente.getFoto() != null) {
                storageService.deletarArquivo(palestranteExistente.getFoto());
            }

            String novoCaminho = storageService.salvarArquivo(novaFoto);
            palestranteExistente.setFoto(novoCaminho);
        }


        return repository.save(palestranteExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public PalestranteDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(PalestranteDTO::new).findFirst().orElse(null);
    }
}
