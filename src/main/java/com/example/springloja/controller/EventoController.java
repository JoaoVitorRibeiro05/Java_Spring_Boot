package com.example.springloja.controller;

import com.example.springloja.dto.EventoDTO;
import com.example.springloja.entities.Evento;
import com.example.springloja.services.EventoService;
import com.example.springloja.services.StorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/eventos")
@CrossOrigin
@Tag(name="Produtos", description = "Gerenciamento de estoque de produtos")
public class EventoController {
    @Autowired
    private EventoService service;

    @Autowired
    private StorageService storageService;

    @GetMapping
    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista completa de produtos com suas respectivas categorias")
    public List<EventoDTO> listar() {
        return service.listarTodos();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "bearerAuth")
    public String criar(@Valid @RequestPart("evento") Evento evento,
                        @RequestPart(value = "banner", required = false) MultipartFile banner,
                        @RequestPart(value = "programacao", required = false) MultipartFile programacao) {

        if (banner != null && !banner.isEmpty()) {
            String caminho = storageService.salvarArquivo(banner);
            evento.setBanner(caminho);
        }

        if (programacao != null && !programacao.isEmpty()) {
            String caminho = storageService.salvarArquivo(programacao);
            evento.setProgramacao(caminho);
        }

        service.salvar(evento);
        return "Produto criado com sucesso!";
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "bearerAuth")
    public String atualizar(
            @PathVariable Long id,
            @Valid @RequestPart("evento") Evento evento,
            @RequestPart(value = "banner", required = false) MultipartFile banner,
            @RequestPart(value = "programacao", required = false) MultipartFile programacao) {

        service.atualizar(id, evento, banner, programacao);
        return "Produto atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Produto deletado com sucesso!";
    }



    @GetMapping("/{id}")
    public ResponseEntity<EventoDTO> buscarPorId(@PathVariable Long id){
        EventoDTO obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
