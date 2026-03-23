package com.example.demo.repository;

import com.example.demo.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Só isso! O Spring implementa tudo automaticamente 🤯
    // Já tens: findAll(), findById(), save(), deleteById()...
}
