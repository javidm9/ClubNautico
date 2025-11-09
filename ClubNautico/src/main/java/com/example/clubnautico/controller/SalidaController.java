package com.example.clubnautico.controller;

import com.example.clubnautico.model.Salida;
import com.example.clubnautico.service.SalidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class SalidaController {

	@Autowired
	private SalidaService salidaService;

	public void crearSalida(Salida salida) {
		Salida sal = salidaService.crearSalida(salida);
		System.out.println("Salida creada: " + sal);
	}

	public void mostrarTodas() {
		List<Salida> salidas = salidaService.obtenerTodas();
		if (salidas.isEmpty()) {
			System.out.println("No hay salidas registradas.");
		} else {
			salidas.forEach(System.out::println);
		}
	}

	public void buscarPorId(Long id) {
		Optional<Salida> salida = salidaService.obtenerPorId(id);
		if (salida.isPresent()) {
			System.out.println(salida.get());
		} else {
			System.out.println("No se encontró ninguna salida con ID: " + id);
		}
	}

	public void eliminarSalida(Long id) {
		boolean eliminado = salidaService.eliminarSalida(id);
		if (eliminado) {
			System.out.println("Salida eliminada.");
		} else {
			System.out.println("No se encontró la salida con ID: " + id);
		}
	}
}