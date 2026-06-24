package com.junior.todoapp.service;

import com.junior.todoapp.model.Tarefa;
import com.junior.todoapp.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Service → marca esta classe como componente de lógica de negócio.
 * A camada Service fica entre o Controller e o Repository.
 * Toda regra de negócio fica aqui, não no Controller.
 */
@Service
public class TarefaService {

    // @Autowired → Spring injeta automaticamente a dependência
    @Autowired
    private TarefaRepository repository;

    /** Retorna todas as tarefas */
    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    /** Retorna tarefas filtradas por status (concluída ou não) */
    public List<Tarefa> listarPorStatus(boolean concluida) {
        return repository.findByConcluida(concluida);
    }

    /** Busca tarefa por ID ou lança exceção se não existir */
    public Tarefa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
    }

    /** Cria uma nova tarefa */
    public Tarefa criar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    /** Atualiza uma tarefa existente */
    public Tarefa atualizar(Long id, Tarefa dadosNovos) {
        Tarefa tarefaExistente = buscarPorId(id);

        // Atualiza apenas os campos recebidos
        tarefaExistente.setTitulo(dadosNovos.getTitulo());
        tarefaExistente.setDescricao(dadosNovos.getDescricao());
        tarefaExistente.setConcluida(dadosNovos.isConcluida());

        return repository.save(tarefaExistente);
    }

    /** Marca uma tarefa como concluída */
    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setConcluida(true);
        return repository.save(tarefa);
    }

    /** Deleta uma tarefa */
    public void deletar(Long id) {
        buscarPorId(id); // verifica se existe antes de deletar
        repository.deleteById(id);
    }

    /** Busca tarefas pelo título */
    public List<Tarefa> buscarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }
}
