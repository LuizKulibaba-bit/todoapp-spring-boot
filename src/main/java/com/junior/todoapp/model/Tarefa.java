package com.junior.todoapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * @Entity  → diz ao JPA que esta classe é uma tabela no banco
 * @Table   → nome da tabela (opcional, usa o nome da classe por padrão)
 */
@Entity
@Table(name = "tarefas")
public class Tarefa {

    // @Id          → chave primária
    // @GeneratedValue → auto incremento (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @NotBlank   → validação: não pode ser vazio
    // @Size       → validação: tamanho mínimo e máximo
    @NotBlank(message = "O título não pode estar vazio")
    @Size(min = 3, max = 100, message = "Título deve ter entre 3 e 100 caracteres")
    @Column(nullable = false)
    private String titulo;

    @Size(max = 500, message = "Descrição pode ter no máximo 500 caracteres")
    private String descricao;

    private boolean concluida = false;

    // @Column com definição extra
    @Column(name = "criada_em", updatable = false)
    private LocalDateTime criadaEm;

    private LocalDateTime atualizadaEm;

    // @PrePersist → executado automaticamente antes de salvar pela 1ª vez
    @PrePersist
    public void prePersist() {
        this.criadaEm = LocalDateTime.now();
        this.atualizadaEm = LocalDateTime.now();
    }

    // @PreUpdate → executado automaticamente antes de atualizar
    @PreUpdate
    public void preUpdate() {
        this.atualizadaEm = LocalDateTime.now();
    }

    // =====================
    // Getters e Setters
    // =====================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }

    public LocalDateTime getCriadaEm() { return criadaEm; }

    public LocalDateTime getAtualizadaEm() { return atualizadaEm; }
}
