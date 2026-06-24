package com.junior.todoapp.repository;

import com.junior.todoapp.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JpaRepository<Tarefa, Long> já entrega de graça:
 *   - findAll()          → lista todas
 *   - findById(id)       → busca por id
 *   - save(tarefa)       → salva ou atualiza
 *   - deleteById(id)     → deleta por id
 *   - count()            → conta registros
 *   - existsById(id)     → verifica se existe
 *
 * Abaixo, métodos extras gerados automaticamente pelo nome do método!
 * Spring lê o nome e monta o SQL sozinho.
 */
@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    // SELECT * FROM tarefas WHERE concluida = ?
    List<Tarefa> findByConcluida(boolean concluida);

    // SELECT * FROM tarefas WHERE titulo LIKE '%?%'
    List<Tarefa> findByTituloContainingIgnoreCase(String titulo);
}
