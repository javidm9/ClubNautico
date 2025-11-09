package com.example.clubnautico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
public class Salida {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotNull(message = "La fecha y hora de salida es obligatoria")
	private LocalDateTime fechaHoraSalida;
	@NotBlank(message = "El destino es obligatorio")
	private String destino;
	@NotBlank(message = "El nombre del patrón es obligatorio")
	private String Patron;
	@NotBlank(message = "El DNI del patrón es obligatorio")
	@Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres")
	private String dniPatron;
	@NotBlank(message = "El teléfono del patrón es obligatorio")
	@Pattern(regexp = "^\\d{9}$", message = "Teléfono del patrón inválido")
	private String telefonoPatron;

	@ManyToOne
	@JoinColumn(name = "barco_id")
	private Barco barco;

	public Salida() {
	}

	public Salida(LocalDateTime fechaHoraSalida, String destino, String nombrePatron, String dniPatron,
			String telefonoPatron, Barco barco) {
		this.fechaHoraSalida = fechaHoraSalida;
		this.destino = destino;
		this.Patron = nombrePatron;
		this.dniPatron = dniPatron;
		this.telefonoPatron = telefonoPatron;
		this.barco = barco;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getFechaHoraSalida() {
		return fechaHoraSalida;
	}

	public void setFechaHoraSalida(LocalDateTime fechaHoraSalida) {
		this.fechaHoraSalida = fechaHoraSalida;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getPatron() {
		return Patron;
	}

	public void setPatron(String patron) {
		Patron = patron;
	}

	public String getDniPatron() {
		return dniPatron;
	}

	public void setDniPatron(String dniPatron) {
		this.dniPatron = dniPatron;
	}

	public String getTelefonoPatron() {
		return telefonoPatron;
	}

	public void setTelefonoPatron(String telefonoPatron) {
		this.telefonoPatron = telefonoPatron;
	}

	public Barco getBarco() {
		return barco;
	}

	public void setBarco(Barco barco) {
		this.barco = barco;
	}

	@Override
	public String toString() {
		return "Salida [id=" + id + ", fechaHoraSalida=" + fechaHoraSalida + ", destino=" + destino + ", Patron="
				+ Patron + ", dniPatron=" + dniPatron + ", telefonoPatron=" + telefonoPatron + ", barco=" + barco + "]";
	}

}