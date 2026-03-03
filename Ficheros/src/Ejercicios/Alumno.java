package Ejercicios;

import java.time.LocalDate;

public class Alumno {
	private String nombre;
	private String primerApellido;
	private double nota;
	private LocalDate fechaNacimiento;

	public Alumno() {
	}

	public Alumno(String nombre, String primerApellido, double nota, LocalDate fechaNacimiento) {
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.nota = nota;
		this.fechaNacimiento = fechaNacimiento;
	}

	public double getNota() {
		return nota;
	}

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", primerApellido=" + primerApellido + ", nota=" + nota
				+ ", fechaNacimiento=" + fechaNacimiento + "]";
	}

}
