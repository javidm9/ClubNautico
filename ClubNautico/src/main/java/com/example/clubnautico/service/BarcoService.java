package com.example.clubnautico.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.clubnautico.model.Barco;
import com.example.clubnautico.repository.BarcoRepository;

@Service
public class BarcoService {

	@Autowired
	private BarcoRepository barcoRepository;

	public Barco crearBarco(Barco barco) {
		return barcoRepository.save(barco);
	}

	public List<Barco> obtenerTodos() {
		return barcoRepository.findAll();
	}

	public Optional<Barco> obtenerPorId(Long id) {
		return barcoRepository.findById(id);
	}

	public boolean eliminarBarco(Long id) {
		if (barcoRepository.existsById(id)) {
			barcoRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
