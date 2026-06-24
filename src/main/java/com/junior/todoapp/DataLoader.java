package com.junior.todoapp;

import com.junior.todoapp.model.Tarefa;
import com.junior.todoapp.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * CommandLineRunner → executa este código assim que a aplicação iniciar.
 * Útil para popular o banco com dados de exemplo.
 */
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TarefaRepository repository;

    @Override
    public void run(String... args) {
        // Dados de exemplo para testar a API
        Tarefa t1 = new Tarefa();
        t1.setTitulo("Estudar Spring Boot");
        t1.setDescricao("Ver os conceitos de Controller, Service e Repository");
        t1.setConcluida(false);

        Tarefa t2 = new Tarefa();
        t2.setTitulo("Criar projeto no GitHub");
        t2.setDescricao("Fazer o primeiro commit do projeto todo-app");
        t2.setConcluida(true);

        Tarefa t3 = new Tarefa();
        t3.setTitulo("Estudar JPA e Hibernate");
        t3.setDescricao("Entender @Entity, @Id, @GeneratedValue e relacionamentos");
        t3.setConcluida(false);

        repository.save(t1);
        repository.save(t2);
        repository.save(t3);

        System.out.println(">>> 3 tarefas de exemplo criadas no banco!\n");
    }
}
