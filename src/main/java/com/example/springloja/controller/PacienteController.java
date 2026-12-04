package com.example.springloja.controller;

import com.example.springloja.dto.PacienteDTO;
import com.example.springloja.entities.Paciente;
import com.example.springloja.services.PacienteService;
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
@RequestMapping("/pacientes")
@CrossOrigin
//Tag(name="Produtos", description = "Gerenciamento de estoque de produtos")
public class PacienteController {
    @Autowired
    private PacienteService service;

    @Autowired
    private StorageService storageService;

    @GetMapping
    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista completa de produtos com suas respectivas categorias")
    public List<PacienteDTO> listar() {
        return service.listarTodos();
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    public String criar(@Valid @RequestBody Paciente paciente) {
        service.salvar(paciente);
        return "Produto " + paciente.getNome() + " criado com sucesso!";
    }

    @PutMapping(value = "/{id}")
    @SecurityRequirement(name = "bearerAuth")
    public String atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Paciente paciente) {

        service.atualizar(id, paciente);
        return "Produto atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Produto deletado com sucesso!";
    }



    @GetMapping("/{id}")
    public ResponseEntity<PacienteDTO> buscarPorId(@PathVariable Long id){
        PacienteDTO obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }
}
