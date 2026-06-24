package com.junior.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
@SpringBootApplication
public class TodoAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodoAppApplication.class, args);
        System.out.println("\n===================================");
        System.out.println("  API de Tarefas rodando!");
        System.out.println("  http://localhost:8080/tarefas");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("===================================\n");
    }
}
