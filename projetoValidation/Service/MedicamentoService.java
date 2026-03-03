package com.projetoValidation.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoValidation.Entities.Medicamento;
import com.projetoValidation.Repository.MedicamentoRepository;


@Service
public class MedicamentoService {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public Medicamento buscarMedicamentoPorId(Long id) {
        Optional<Medicamento> medicamento = medicamentoRepository.findById(id);
        return medicamento.orElse(null);
    }

    public List<Medicamento> buscarTodosMedicamentos() {
        return medicamentoRepository.findAll();
    }

    public Medicamento salvarMedicamento(Medicamento medicamento) {
        return medicamentoRepository.save(medicamento);
    }

    public Medicamento atualizarMedicamento(Long id, Medicamento medicamento) {
        if (medicamentoRepository.existsById(id)) {
            medicamento.setId(id);
            return medicamentoRepository.save(medicamento);
        }
        return null;
    }

    public boolean apagarMedicamento(Long id) {
        if (medicamentoRepository.existsById(id)) {
            medicamentoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}