package Practica_15.Colec_Ejer_05_Nacionalidades;

import java.util.Objects;

public class Alumno {
	private String nombre;
	private double nota;
	private String nacionalidad;

	public Alumno() {

	}

	public Alumno(String nombre) {
		this.nombre = nombre;
	}

	public Alumno(String nombre, double nota) {
		this.nombre = nombre;
		this.nota = nota;
	}

	public String getNombre() {
		return nombre;
	}

	public double getNota() {
		return nota;
	}

	public void setNota(double nota) {
		this.nota = nota;
	}

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", nota=" + nota + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Alumno other = (Alumno) obj;
		return Objects.equals(nombre, other.nombre);
	}

}
