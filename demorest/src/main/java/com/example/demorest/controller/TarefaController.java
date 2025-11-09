package com.example.demorest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demorest.model.Tarefa;
import com.example.demorest.repository.TarefaRepository;

@RestController
@RequestMapping({ "/tarefas" })
public class TarefaController {
	private TarefaRepository repository;

	TarefaController(TarefaRepository tarefaRepository) {
		this.repository = tarefaRepository;
	}
//Consultar todas as tarefas
	@GetMapping
	public List<?> findAll() {
		return repository.findAll();
	}
// Consultar tarefa específica por ID
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable long id) {
		return repository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Tarefa create(@RequestBody Tarefa tarefa) {
		return repository.save(tarefa);
	}
//Atualizar tarefa existente
	@PutMapping(value = "/{id}")
	public ResponseEntity<Tarefa> tarefaAtualizada(@PathVariable("id") long id, @RequestBody Tarefa tarefaAtualizada) {
		return repository.findById(id).map(tarefa -> {
			tarefa.setNome(tarefaAtualizada.getNome());
			tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
			tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
			Tarefa tarefaSalva= repository.save(tarefa);
			return ResponseEntity.ok(tarefaSalva);
		}).orElse(ResponseEntity.notFound().build());
	}
//Remover tarefa
	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<Void> removerTarefa(@PathVariable long id) {
	    if (!repository.existsById(id)) {
	        return ResponseEntity.notFound().build();
	    }
	    repository.deleteById(id);                  
	    return ResponseEntity.noContent().build();  
	}

}