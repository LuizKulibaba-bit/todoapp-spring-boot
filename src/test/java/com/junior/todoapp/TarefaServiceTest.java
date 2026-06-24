package com.junior.todoapp;

import com.junior.todoapp.model.Tarefa;
import com.junior.todoapp.repository.TarefaRepository;
import com.junior.todoapp.service.TarefaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @SpringBootTest → sobe a aplicação completa para testar
 * Testes garantem que o código funciona corretamente
 */
@SpringBootTest
class TarefaServiceTest {

    @Autowired
    private TarefaService service;

    @Autowired
    private TarefaRepository repository;

    @Test
    void deveCriarTarefa() {
        Tarefa t = new Tarefa();
        t.setTitulo("Tarefa de teste");
        t.setDescricao("Criada pelo teste automatizado");

        Tarefa salva = service.criar(t);

        assertNotNull(salva.getId());
        assertEquals("Tarefa de teste", salva.getTitulo());
        assertFalse(salva.isConcluida());
    }

    @Test
    void deveConcluirTarefa() {
        Tarefa t = new Tarefa();
        t.setTitulo("Tarefa para concluir");
        Tarefa salva = service.criar(t);

        Tarefa concluida = service.concluir(salva.getId());

        assertTrue(concluida.isConcluida());
    }

    @Test
    void deveLancarExcecaoQuandoIdNaoExiste() {
        assertThrows(RuntimeException.class, () -> {
            service.buscarPorId(9999L);
        });
    }

    @Test
    void deveListarTarefasPorStatus() {
        // Cria uma concluída e uma pendente
        Tarefa pendente = new Tarefa();
        pendente.setTitulo("Pendente");
        service.criar(pendente);

        Tarefa concluida = new Tarefa();
        concluida.setTitulo("Concluida");
        concluida.setConcluida(true);
        service.criar(concluida);

        List<Tarefa> pendentes = service.listarPorStatus(false);
        List<Tarefa> concluidas = service.listarPorStatus(true);

        assertTrue(pendentes.size() >= 1);
        assertTrue(concluidas.size() >= 1);
    }
}
