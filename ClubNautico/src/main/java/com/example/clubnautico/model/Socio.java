package com.example.clubnautico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Socio {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@NotBlank(message = "El DNI no puede estar vacío")
	@Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres")
	private String dni;
	@NotBlank(message = "Debe introducir su nombre")
	private String nombre;
	@NotBlank(message = "Debe introducir sus apellidos")
	private String apellidos;
	@Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos")
	private String telefono;

	public Socio() {
	}

	public Socio(String dni, String nombre, String apellidos, String telefono) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
	}

	public Socio(long id, String dni, String nombre, String apellidos, String telefono) {
		this.id = id;
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Socio [id=" + id + ", dni=" + dni + ", nombre=" + nombre + ", apellidos=" + apellidos + ", telefono="
				+ telefono + "]";
	}

}