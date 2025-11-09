package com.example.clubnautico.controller;

import com.example.clubnautico.model.Socio;
import com.example.clubnautico.service.SocioService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class SocioControllerTest {

    @Mock
    private SocioService socioService;

    @InjectMocks
    private SocioController socioController;

    public SocioControllerTest() {
        MockitoAnnotations.openMocks(this); 
    }

    @Test
    public void testCrearSocio() {
        Socio socio = new Socio("54678999S", "Javi", "Díaz", "638997766");

        
        when(socioService.crearSocio(socio)).thenReturn(socio);

        
        socioController.crearSocio(socio);

        
        verify(socioService, times(1)).crearSocio(socio);
    }
}