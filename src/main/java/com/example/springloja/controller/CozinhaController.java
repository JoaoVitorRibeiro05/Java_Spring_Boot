package com.example.springloja.controller;

import com.example.springloja.entities.Cozinha;
import com.example.springloja.services.CozinhaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cozinhas")
@CrossOrigin
public class CozinhaController {
    @Autowired
    private CozinhaService service;

    @GetMapping
    public List<Cozinha> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public String salvar(@Valid @RequestBody Cozinha cozinha) {
        service.salvar(cozinha);
        return "Categoria salva com sucesso!";
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id,@Valid @RequestBody Cozinha Cozinha){
        Cozinha.setId(id);
        service.atualizar(Cozinha);
        return "Categoria atualizada com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Categoria deletada com sucesso!";
    }


    @GetMapping("/{id}")
    public ResponseEntity<Cozinha> buscarPorId(@PathVariable Long id){
        Cozinha obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }

}
