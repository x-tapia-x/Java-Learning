package repaso_Colecciones1;

import java.time.LocalDate;

public class Persona {

	String nombre;
	int edad;
	LocalDate fechaNacimiento;
	char sexo; // 'M' o 'F'

	public Persona(String nombre, int edad, LocalDate fechaNacimiento, char sexo) {
		this.nombre = nombre;
		this.edad = edad;
		this.fechaNacimiento = fechaNacimiento;
		this.sexo = sexo;
	}

	public void cumplirAños() {
		this.edad++;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", fechaNacimiento=" + fechaNacimiento + ", sexo="
				+ sexo + "]";
	}
	
}