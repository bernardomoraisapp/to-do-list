package treinamento.to_do_list.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import treinamento.to_do_list.entity.StatusTarefa;
import treinamento.to_do_list.entity.Tarefa;
import treinamento.to_do_list.service.TarefaService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<Tarefa> inserirTarefa(@RequestBody Tarefa tarefa) {
        Tarefa novaTarefa = tarefaService.inserir(tarefa);
        return ResponseEntity.created(URI.create("/tarefas/" + novaTarefa.getId())).body(novaTarefa);
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> buscarTodos() {
        return ResponseEntity.ok(tarefaService.buscar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Integer id, @RequestBody Tarefa tarefa) {
        Tarefa tarefaAtualizada = tarefaService.atualizar(id, tarefa);
        return ResponseEntity.ok(tarefaAtualizada);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarId (@PathVariable Integer id) {
        tarefaService.deletar(id);
        return ResponseEntity.noContent().build();

    }
    @GetMapping("/filtro/status")
    public ResponseEntity<List<Tarefa>> filtrarStatus(@RequestParam StatusTarefa status) {
        List<Tarefa> tarefas = tarefaService.listarPorStatus(status);
        if (tarefas.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(tarefas);
        }
    }
}
