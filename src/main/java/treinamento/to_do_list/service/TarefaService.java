package treinamento.to_do_list.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import treinamento.to_do_list.entity.StatusTarefa;
import treinamento.to_do_list.entity.Tarefa;
import treinamento.to_do_list.repository.TarefaRepository;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public Tarefa inserir(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> buscar(){
        return tarefaRepository.findAll();
    }

    public Tarefa atualizar(Integer id, Tarefa tarefa) {
        Tarefa tarefaAtualizada = tarefaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa Não Encontrada"));
        tarefaAtualizada.setTitulo(tarefa.getTitulo() != null && !tarefa.getTitulo().isBlank() ? tarefa.getTitulo() : tarefaAtualizada.getTitulo());
        tarefaAtualizada.setDescricao(tarefa.getDescricao() != null && !tarefa.getDescricao().isBlank() ? tarefa.getDescricao() : tarefaAtualizada.getDescricao());
        tarefaAtualizada.setStatus(tarefa.getStatus() != null && !tarefa.getDescricao().isBlank() ? tarefa.getStatus() : tarefaAtualizada.getStatus());
        return tarefaRepository.save(tarefaAtualizada);
    }

    public void deletar(Integer id) {
        tarefaRepository.deleteById(id);
    }

    public List<Tarefa> listarPorStatus(StatusTarefa status){
        return tarefaRepository.findByStatus(status);
    }
}
