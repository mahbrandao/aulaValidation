package com.aprendendoValidation.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aprendendoValidation.Entity.Medicamento;
import com.aprendendoValidation.Repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	final private MedicamentoRepository medicamentoRepository;

	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
		this.medicamentoRepository = medicamentoRepository;
	}

	public List<Medicamento> buscarTodosMedicamentoes() {
		return medicamentoRepository.findAll();
	}

	public Medicamento buscarMedicamentoPorId(Long id) {
		Optional<Medicamento> medicamento = medicamentoRepository.findById(id);
		return medicamento.orElse(null);
	}

	public Medicamento salvarMedicamento(Medicamento atMedicamento) {
		return medicamentoRepository.save(atMedicamento);
	}

	public Medicamento atualizarMedicamento(Long id, Medicamento atMedicamento) {
		Optional<Medicamento> exeMedicamento = medicamentoRepository.findById(id);
		if (exeMedicamento.isPresent()) {
			atMedicamento.setId(id);
			return medicamentoRepository.save(atMedicamento);
		} else {
			return null;
		}
	}

	public Boolean apagarMedicamento(Long id) {
		Optional<Medicamento> exeMedicamento = medicamentoRepository.findById(id);
		if (exeMedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
