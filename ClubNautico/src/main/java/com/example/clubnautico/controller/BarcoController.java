package com.example.clubnautico.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.clubnautico.model.Barco;
import com.example.clubnautico.service.BarcoService;

@Component
public class BarcoController {

	@Autowired
    private BarcoService barcoService;

    public void crearBarco(Barco barco) {
        Barco nuevo = barcoService.crearBarco(barco);
        System.out.println("Barco creado: " + nuevo);
    }

    public void mostrarTodos() {
        List<Barco> barcos = barcoService.obtenerTodos();
        if (barcos.isEmpty()) {
            System.out.println("No hay barcos registrados.");
        } else {
            barcos.forEach(System.out::println);
        }
    }

    public void buscarPorId(Long id) {
        Optional<Barco> barco = barcoService.obtenerPorId(id);
        if (barco.isPresent()) {
            System.out.println(barco.get());
        } else {
            System.out.println("No se encontró ningún barco con ID " + id);
        }
    }

    public void eliminarBarco(Long id) {
        boolean eliminado = barcoService.eliminarBarco(id);
        if (eliminado) {
            System.out.println("Barco eliminado correctamente.");
        } else {
            System.out.println("No se encontró el barco con ID " + id);
        }
    }
}

