package com.example.clubnautico.service;

import com.example.clubnautico.model.Salida;
import com.example.clubnautico.repository.SalidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalidaService {

    @Autowired
    private SalidaRepository salidaRepository;

    public Salida crearSalida(Salida salida) {
        return salidaRepository.save(salida);
    }

    public List<Salida> obtenerTodas() {
        return salidaRepository.findAll();
    }

    public Optional<Salida> obtenerPorId(Long id) {
        return salidaRepository.findById(id);
    }

    public boolean eliminarSalida(Long id) {
        if (salidaRepository.existsById(id)) {
            salidaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}