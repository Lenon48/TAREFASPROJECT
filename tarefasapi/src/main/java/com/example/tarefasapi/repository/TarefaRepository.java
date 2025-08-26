package com.example.tarefasapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tarefasapi.model.Tarefa;

// não precisa implementar nada, o Spring já cria tudo automático
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
