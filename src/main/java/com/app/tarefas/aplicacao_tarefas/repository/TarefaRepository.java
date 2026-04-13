package com.app.tarefas.aplicacao_tarefas.repository;

import com.app.tarefas.aplicacao_tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
