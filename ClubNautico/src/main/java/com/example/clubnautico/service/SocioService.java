package com.example.clubnautico.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.clubnautico.model.Socio;
import com.example.clubnautico.repository.SocioRepository;
import java.util.*;

@Service
public class SocioService {

	@Autowired
	private SocioRepository socioRepository;

	public Socio crearSocio(Socio socio) {
		return socioRepository.save(socio);
	}

	public boolean eliminarSocio(Long id) {
		if (socioRepository.existsById(id)) {
			socioRepository.deleteById(id);
			return true;
		}
		return false;
	}

	public List<Socio> obtenerTodos() {
		return socioRepository.findAll();
	}

	public Optional<Socio> obtenerPorId(Long id) {
		return socioRepository.findById(id);
	}

}
