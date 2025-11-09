package com.example.clubnautico.controller;

import com.example.clubnautico.model.Barco;
import com.example.clubnautico.service.BarcoService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class BarcoControllerTest {

    @Mock
    private BarcoService barcoService;

    @InjectMocks
    private BarcoController barcoController;

    public BarcoControllerTest() {
        MockitoAnnotations.openMocks(this); // 
    }

    @Test
    public void testCrearBarco() {
        Barco barco = new Barco("BARCO123", "BARQUITO", 1, 55.0, null);

        when(barcoService.crearBarco(barco)).thenReturn(barco);

        barcoController.crearBarco(barco);

        verify(barcoService).crearBarco(barco); 
    }
}
