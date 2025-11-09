package com.example.clubnautico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Barco {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "La matrícula es necesaria")
	private String matricula;
	@NotBlank(message = "El nombre del barco es necesario")
	private String nombre;
	@Min(value = 1, message = "El número de amarre debe ser mayor que cero")
	private int numeroAmarre;
	@DecimalMin(value = "0.0", inclusive = false, message = "La cuota debe ser mayor que cero")
	private double cuota;

	@ManyToOne
	@JoinColumn(name = "socio_id")
	@NotNull(message = "El barco debe estar asociado a un socio")
	private Socio socio;

	public Barco() {
	}

	public Barco(String matricula, String nombre, int numeroAmarre, double cuota, Socio socio) {
		this.matricula = matricula;
		this.nombre = nombre;
		this.numeroAmarre = numeroAmarre;
		this.cuota = cuota;
		this.socio = socio;
	}

	public Long getId() {
		return id;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNumeroAmarre() {
		return numeroAmarre;
	}

	public void setNumeroAmarre(int numeroAmarre) {
		this.numeroAmarre = numeroAmarre;
	}

	public double getCuota() {
		return cuota;
	}

	public void setCuota(double cuota) {
		this.cuota = cuota;
	}

	public Socio getSocio() {
		return socio;
	}

	public void setSocio(Socio socio) {
		this.socio = socio;
	}

	@Override
	public String toString() {
		return "Barco{" + "id=" + id + ", matricula='" + matricula + '\'' + ", nombre='" + nombre + '\''
				+ ", numeroAmarre=" + numeroAmarre + ", cuota=" + cuota + ", socio="
				+ (socio != null ? socio.getNombre() + " " + socio.getApellidos() : "sin asignar") + '}';
	}
}
