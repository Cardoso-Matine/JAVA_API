package com.example.demo.model;

import jakarta.persistence.*;

@Entity                          // diz que é uma tabela no banco
@Table(name = "tarefas")         // nome da tabela
public class Tarefa {

    @Id                          // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto incremento
    private Long id;

    @Column(nullable = false)    // coluna obrigatória
    private String titulo;

    private boolean concluida;

    public Tarefa() {}

    public Tarefa(Long id, String titulo, boolean concluida) {
        this.id = id;
        this.titulo = titulo;
        this.concluida = concluida;
    }

    // Getters e Setters (iguais aos anteriores)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }
}