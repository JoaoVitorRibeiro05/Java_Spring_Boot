package com.example.springloja.controller;

import com.example.springloja.entities.Medico;
import com.example.springloja.services.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
@CrossOrigin
public class MedicoController {
    @Autowired
    private MedicoService service;

    @GetMapping
    public List<Medico> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public String salvar(@Valid @RequestBody Medico Medico) {
        service.salvar(Medico);
        return "Categoria salva com sucesso!";
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id,@Valid @RequestBody Medico Medico){
        Medico.setId(id);
        service.atualizar(Medico);
        return "Categoria atualizada com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Categoria deletada com sucesso!";
    }


    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscarPorId(@PathVariable Long id){
        Medico obj = service.buscarPorId(id);

        if (obj != null){
            return ResponseEntity.ok().body(obj);
        } else{
            return ResponseEntity.notFound().build();
        }
    }

}
