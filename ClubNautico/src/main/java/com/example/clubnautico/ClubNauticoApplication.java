package com.example.clubnautico;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.clubnautico.controller.BarcoController;
import com.example.clubnautico.controller.SalidaController;
import com.example.clubnautico.controller.SocioController;
import com.example.clubnautico.model.Barco;
import com.example.clubnautico.model.Salida;
import com.example.clubnautico.model.Socio;

@SpringBootApplication
public class ClubNauticoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ClubNauticoApplication.class, args);

		SocioController socioController = context.getBean(SocioController.class);
		BarcoController barcoController = context.getBean(BarcoController.class);
		SalidaController salidaController = context.getBean(SalidaController.class);
		
		Socio s1 = new Socio("54678999S", "Javi", "Díaz", "638997766");
		Socio s2 = new Socio("53945678F", "Rafa", "Díaz", "656778899");
		Socio s3 = new Socio("53657892D", "María", "Prieto", "678988977");

		socioController.crearSocio(s1);
		socioController.crearSocio(s2);
		socioController.crearSocio(s3);

		Barco b1 = new Barco("BARCO123", "BARQUITO", 1, 55.0, s1);
		barcoController.crearBarco(b1);

		Salida sal1 = new Salida(LocalDateTime.now(), "Mallorca", "Juan", "53897654F", "678999543", b1);
		salidaController.crearSalida(sal1);
		
		socioController.obtenerTodos();
		barcoController.mostrarTodos();
	}
}