package treinamento.to_do_list.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import treinamento.to_do_list.entity.StatusTarefa;
import treinamento.to_do_list.entity.Tarefa;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {
    List<Tarefa> findByStatus(StatusTarefa status);
}
