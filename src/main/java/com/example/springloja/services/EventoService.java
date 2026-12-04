package com.example.springloja.services;

import com.example.springloja.dto.EventoDTO;
import com.example.springloja.entities.Evento;
import com.example.springloja.repositories.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    @Autowired
    private StorageService storageService;

    public List<EventoDTO> listarTodos() {
        return repository.findAll().stream().map(EventoDTO::new).toList();
    }

    public void salvar(Evento evento) {
        repository.save(evento);
    }

    @Transactional
    public Evento atualizar(Long id, Evento dadosAtualizados, MultipartFile novoBanner, MultipartFile novaProgramacao) {
        Evento eventoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        // Atualiza os campos normais
        eventoExistente.setTitulo(dadosAtualizados.getTitulo());
        eventoExistente.setDescricao(dadosAtualizados.getDescricao());
        eventoExistente.setDataEvento(dadosAtualizados.getDataEvento());
        eventoExistente.setPreco(dadosAtualizados.getPreco());
        eventoExistente.setVagas(dadosAtualizados.getVagas());
        //eventoExistente.setBanner(dadosAtualizados.getBanner());
        //eventoExistente.setProgramacao(dadosAtualizados.getProgramacao());
        eventoExistente.setPalestrante(dadosAtualizados.getPalestrante());
        eventoExistente.setEspaco(dadosAtualizados.getEspaco());

        if (novoBanner != null && !novoBanner.isEmpty()) {
            if (eventoExistente.getBanner() != null) {
                storageService.deletarArquivo(eventoExistente.getBanner());
            }

            String novoCaminho = storageService.salvarArquivo(novoBanner);
            eventoExistente.setBanner(novoCaminho);
        }
        if (novaProgramacao != null && !novaProgramacao.isEmpty()) {
            if (eventoExistente.getProgramacao() != null) {
                storageService.deletarArquivo(eventoExistente.getProgramacao());
            }

            String novoCaminho = storageService.salvarArquivo(novaProgramacao);
            eventoExistente.setProgramacao(novoCaminho);
        }

        return repository.save(eventoExistente);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }



    public EventoDTO buscarPorId(Long id){
        return repository.findById(id).stream().map(EventoDTO::new).findFirst().orElse(null);
    }
}
