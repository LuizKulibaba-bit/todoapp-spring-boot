package com.junior.todoapp.controller;

import com.junior.todoapp.model.Tarefa;
import com.junior.todoapp.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController  → combina @Controller + @ResponseBody (retorna JSON automaticamente)
 * @RequestMapping  → prefixo de todas as rotas desta classe
 */
@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService service;

    /**
     * GET /tarefas
     * GET /tarefas?concluida=true
     * Lista todas ou filtra por status
     */
    @GetMapping
    public ResponseEntity<List<Tarefa>> listar(
            @RequestParam(required = false) Boolean concluida) {

        List<Tarefa> tarefas;

        if (concluida != null) {
            tarefas = service.listarPorStatus(concluida);
        } else {
            tarefas = service.listarTodas();
        }

        return ResponseEntity.ok(tarefas); // 200 OK
    }

    /**
     * GET /tarefas/{id}
     * Busca uma tarefa pelo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        Tarefa tarefa = service.buscarPorId(id);
        return ResponseEntity.ok(tarefa); // 200 OK
    }

    /**
     * GET /tarefas/buscar?titulo=estudar
     * Busca tarefas pelo título
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Tarefa>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(service.buscarPorTitulo(titulo));
    }

    /**
     * POST /tarefas
     * Cria uma nova tarefa
     * @Valid → ativa as validações do model (@NotBlank, @Size)
     */
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        Tarefa criada = service.criar(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada); // 201 Created
    }

    /**
     * PUT /tarefas/{id}
     * Atualiza uma tarefa completa
     */
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Tarefa tarefa) {

        Tarefa atualizada = service.atualizar(id, tarefa);
        return ResponseEntity.ok(atualizada); // 200 OK
    }

    /**
     * PATCH /tarefas/{id}/concluir
     * Marca como concluída sem precisar mandar o objeto inteiro
     */
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> concluir(@PathVariable Long id) {
        Tarefa concluida = service.concluir(id);
        return ResponseEntity.ok(concluida);
    }

    /**
     * DELETE /tarefas/{id}
     * Deleta uma tarefa
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
