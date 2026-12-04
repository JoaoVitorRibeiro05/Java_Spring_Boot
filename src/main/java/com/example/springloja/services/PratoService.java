package com.example.springloja.services;

import com.example.springloja.dto.PratoDTO;
import com.example.springloja.entities.Prato;
import com.example.springloja.repositories.PratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class PratoService {

    @Autowired
    private PratoRepository repository;

    @Autowired
    private StorageService storageService;

    public List<PratoDTO> listarTodos() {
        return repository.findAll().stream().map(PratoDTO::new).toList();
    }

    public void salvar(Prato prato) {
        repository.save(prato);
    }

    @Transactional
    public Prato atualizar(Long id, Prato dadosAtualizados, MultipartFile novaFoto) {
        Prato pratoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        pratoExistente.setNome(dadosAtualizados.getNome());
        pratoExistente.setPreco(dadosAtualizados.getPreco());
        //pratoExistente.setPreco(dadosAtualizados.getPreco());
        //pratoExistente.setFoto(dadosAtualizados.getFoto()); //nao precisa por o campo foto aqui
        pratoExistente.setDataCadastro(dadosAtualizados.getDataCadastro());
        pratoExistente.setChef(dadosAtualizados.getChef());
        pratoExistente.setCozinha(dadosAtualizados.getCozinha());

        if (novaFoto != null && !novaFoto.isEmpty()) {
            if (pratoExistente.getFoto() != null) {
                storageService.deletarArquivo(pratoExistente.getFoto());
            }

            String novoCaminho = storageService.salvarArquivo(novaFoto);
            pratoExistente.setFoto(novoCaminho);
        }


        return repository.save(pratoExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public PratoDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(PratoDTO::new).findFirst().orElse(null);
    }
}
