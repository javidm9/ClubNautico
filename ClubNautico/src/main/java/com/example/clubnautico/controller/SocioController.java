package com.example.clubnautico.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.clubnautico.model.Socio;
import com.example.clubnautico.service.SocioService;

@Component
public class SocioController {

	@Autowired
	private SocioService socioService;

	public void crearSocio(Socio socio) {
		Socio socioCreado = socioService.crearSocio(socio);
		System.out.println("Socio creado: " + socioCreado);
	}

	public void eliminarSocio(Long id) {
		boolean eliminado = socioService.eliminarSocio(id);
		if (eliminado) {
			System.out.println("Socio eliminado con éxito");
		} else {
			System.out.println("No se ha podido encontrar el socio");
		}

	}

	public void obtenerTodos() {
		List<Socio> socios = socioService.obtenerTodos();
		if (socios.isEmpty()) {
			System.out.println("No hay socios registrados");
		} else {
			System.out.println("Lista de socios: ");
			for (Socio socio : socios) {
				System.out.println(socio);
			}
		}

	}

	public void obtenerPorId(Long id) {
		Optional<Socio> socio = socioService.obtenerPorId(id);
		if (socio.isPresent()) {
			System.out.println(socio.get());
		} else {
			System.out.println("El socio con el id " + id + "no se ha encontrado.");
		}
	}
}