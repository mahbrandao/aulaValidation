package com.aprendendoValidation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendendoValidation.Entity.Drogaria;
import com.aprendendoValidation.Service.DrogariaService;

@RestController
@RequestMapping("/drogaria")
public class DrogariaController {

	@Autowired
	private DrogariaService drogariaService;

	public DrogariaController(DrogariaService produtoService) {
		this.drogariaService = produtoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> buscarDrogariaId(@PathVariable Long id) {
		Drogaria drogaria = drogariaService.buscarDrogariaPorId(id);
		if (drogaria != null) {
			return ResponseEntity.ok(drogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Drogaria>> buscarTodosDrogaria() {
		List<Drogaria> produtos = drogariaService.buscarTodosDrogariaes();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Drogaria> salvaProduto(@RequestBody Drogaria drogariaes) {
		Drogaria saveDrogariaes = drogariaService.salvarDrogaria(drogariaes);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveDrogariaes);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alteraProdutos(@PathVariable Long id, @RequestBody Drogaria drogaria) {
		Drogaria atualizaDrogaria = drogariaService.atualizarDrogaria(id, drogaria);
		if (atualizaDrogaria != null) {
			return ResponseEntity.ok(atualizaDrogaria); // Retorna o produto atualizado
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Drogaria> apagaDrogaria(@PathVariable Long id) {
		boolean apagaDrogaria = drogariaService.apagarDrogaria(id);
		if (apagaDrogaria) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}
}
