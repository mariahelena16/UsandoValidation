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

import com.projetoValidation.Entities.Medicamento;
import com.projetoValidation.Service.MedicamentoService;

@RestController
@RequestMapping("/medicamento")
public class MedicamentoController {
	@Autowired
	private MedicamentoService medicamentoService;

	public MedicamentoController(MedicamentoService medicamentoService) {
		this.medicamentoService = medicamentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> buscarMedicamentoId(@PathVariable Long id) {
		Medicamento medicamento = medicamentoService.buscarMedicamentoPorId(id);
		if (medicamento != null) {
			return ResponseEntity.ok(medicamento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Medicamento>> buscarTodosMedicamentos() {
		List<Medicamento> medicamentos = medicamentoService.buscarTodosMedicamentos();
		return ResponseEntity.ok(medicamentos);
	}

	@PostMapping("/")
	public ResponseEntity<Medicamento> salvarMedicamento(@RequestBody Medicamento medicamento) {
		Medicamento saveMedicamento = medicamentoService.salvarMedicamento(medicamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveMedicamento);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Medicamento> alterarMedicamento(@PathVariable Long id, @RequestBody Medicamento medicamento) {
		Medicamento atualizarMedicamento = medicamentoService.atualizarMedicamento(id, medicamento);
		if (atualizarMedicamento != null) {
			return ResponseEntity.ok(atualizarMedicamento);
		} else {
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Medicamento> apagarMedicamento(@PathVariable Long id) {
		boolean apagarMedicamento = medicamentoService.apagarMedicamento(id);
		if (apagarMedicamento) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}