package com.example.springloja.controller;

import com.example.springloja.dto.PalestranteDTO;
import com.example.springloja.entities.Palestrante;
import com.example.springloja.services.PalestranteService;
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
@RequestMapping("/palestrantes")
@CrossOrigin
@Tag(name="Produtos", description = "Gerenciamento de estoque de produtos")
public class PalestranteController {
    @Autowired
    private PalestranteService service;

    @Autowired
    private StorageService storageService;

    @GetMapping
    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista completa de produtos com suas respectivas categorias")
    public List<PalestranteDTO> listar() {
        return service.listarTodos();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "bearerAuth")
    public String criar(@Valid @RequestPart("palestrante") Palestrante palestrante,
                        @RequestPart(value = "foto", required = false) MultipartFile foto) {

        if (foto != null && !foto.isEmpty()) {
            String caminho = storageService.salvarArquivo(foto);
            palestrante.setFoto(caminho);
        }

        service.salvar(palestrante);
        return "Produto " + palestrante.getNome() + " criado com sucesso!";
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "bearerAuth")
    public String atualizar(
            @PathVariable Long id,
            @Valid @RequestPart("palestrante") Palestrante palestrante,
            @RequestPart(value = "foto", required = false) MultipartFile foto) {

        service.atualizar(id, palestrante, foto);
        return "Produto atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Produto deletado com sucesso!";
    }



    @GetMapping("/{id}")
    public ResponseEntity<PalestranteDTO> buscarPorId(@PathVariable Long id){
        PalestranteDTO obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
