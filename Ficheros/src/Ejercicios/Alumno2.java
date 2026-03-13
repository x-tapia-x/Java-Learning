package Ejercicios;

import java.time.LocalDate;

public class Alumno2 {
	private String DNI;
	private String nombre;
	private String apellido;
	private double nota;

	public Alumno2(String dNI, String nombre, String apellido, double nota) {
		DNI = dNI;
		this.nombre = nombre;
		this.apellido = apellido;
		this.nota = nota;
	}

	public String getDNI() {
		return DNI;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public double getNota() {
		return nota;
	}

	public String datos() {
		return DNI + "," + nombre + "," + apellido + "," + nota;
	}

	@Override
	public String toString() {
		return "Alumno2 [DNI=" + DNI + ", nombre=" + nombre + ", apellido=" + apellido + ", nota=" + nota + "]";
	}

}
