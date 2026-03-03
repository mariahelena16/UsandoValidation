package com.projetoValidation.Controller;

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

import com.projetoValidation.Entities.Drogaria;
import com.projetoValidation.Service.DrogariaService;

@RestController
@RequestMapping("/drogaria")
public class DrogariaController {
	@Autowired
	private DrogariaService drogariaService;

	public DrogariaController(DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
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
	public ResponseEntity<List<Drogaria>> buscarTodasDrogarias() {
		List<Drogaria> drogaria = drogariaService.buscarTodasDrogarias();
		return ResponseEntity.ok(drogaria);
	}

	@PostMapping("/")
	public ResponseEntity<Drogaria> salvaDrogaria(@RequestBody Drogaria drogaria) {
		Drogaria saveDrogaria = drogariaService.salvarDrogaria(drogaria);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveDrogaria);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alteraDrogaria(@PathVariable Long id, @RequestBody Drogaria drogaria) {
		Drogaria atualizarDrogaria= drogariaService.atualizarDrogaria(id, drogaria);
		if (atualizarDrogaria != null) {
			return ResponseEntity.ok(atualizarDrogaria); // Retorna o produto atualizado
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Drogaria> apagarDrogaria(@PathVariable Long id) {
		boolean apagarDrogaria = drogariaService.apagarDrogaria(id);
		if (apagarDrogaria) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}
}


