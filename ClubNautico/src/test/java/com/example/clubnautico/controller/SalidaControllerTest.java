package com.example.clubnautico.controller;

import com.example.clubnautico.model.Salida;
import com.example.clubnautico.service.SalidaService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.mockito.Mockito.*;

public class SalidaControllerTest {

    @Mock
    private SalidaService salidaService;

    @InjectMocks
    private SalidaController salidaController;

    public SalidaControllerTest() {
        MockitoAnnotations.openMocks(this); 
    }

    @Test
    public void testCrearSalida() {
    	Salida sal1 = new Salida(LocalDateTime.now(), "Mallorca", "Juan", "53897654F", "678999543", null);
           

        when(salidaService.crearSalida(sal1)).thenReturn(sal1);

        salidaController.crearSalida(sal1);

        verify(salidaService).crearSalida(sal1); 
    }
}
