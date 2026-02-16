package Practica_15.Colec_Ejer_09_Oficina;

import java.util.Objects;

public class Carta {
	private String nombre, ciudad, pais;

	public Carta() {

	}

	public Carta(String nombre) {
		this.nombre = nombre;
	}

	public Carta(String nombre, String pais, String ciudad) {
		this.nombre = nombre;
		this.ciudad = ciudad;
		this.pais = pais;
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public String toString() {
		return "Carta [nombre=" + nombre + ", ciudad=" + ciudad + ", pais=" + pais + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Carta other = (Carta) obj;
		return Objects.equals(nombre, other.nombre);
	}

}
