package com.app.tarefas.aplicacao_tarefas.controller;

import com.app.tarefas.aplicacao_tarefas.model.Tarefa;
import com.app.tarefas.aplicacao_tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
@RestController
public class AdicionarTarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    // Listar todas as tarefas
    @GetMapping
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable long id) {
        return tarefaRepository.findById(id)
                .map(tarefa -> ResponseEntity.ok().body(tarefa))
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar uma tarefa
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarefa salvar(@Validated @RequestBody Tarefa tarefa) {
        System.out.println("Salvando tarefa: " + tarefa.getDescricao());
        return tarefaRepository.save(tarefa);
    }
}
