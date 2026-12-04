package com.example.springloja.controller;

import com.example.springloja.dto.ConsultaDTO;
import com.example.springloja.entities.Consulta;
import com.example.springloja.services.ConsultaService;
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
@RequestMapping("/consultas")
@CrossOrigin
//@Tag(name="Produtos", description = "Gerenciamento de estoque de produtos")
public class ConsultaController {
    @Autowired
    private ConsultaService service;

    @Autowired
    private StorageService storageService;

    @GetMapping
    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista completa de produtos com suas respectivas categorias")
    public List<ConsultaDTO> listar() {
        return service.listarTodos();
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    public String criar(@Valid @RequestBody Consulta consulta) {



        service.salvar(consulta);
        return "Produto  criado com sucesso!";
    }

    @PutMapping(value = "/{id}")
    @SecurityRequirement(name = "bearerAuth")
    public String atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Consulta consulta) {

        service.atualizar(id, consulta);
        return "Produto atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Produto deletado com sucesso!";
    }



    @GetMapping("/{id}")
    public ResponseEntity<ConsultaDTO> buscarPorId(@PathVariable Long id){
        ConsultaDTO obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
