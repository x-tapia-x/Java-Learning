package Practica_15.Colec_Ejer_03_UsuariosCine;

public class Usuario {
	private String nombre;
	private int entradas;

	Usuario() {
	}

	public Usuario(String nombre, int entradas) {
		this.nombre = nombre;
		this.entradas = entradas;
	}

	
	
	public int getEntradas() {
		return entradas;
	}

	@Override
	public String toString() {
		return "Usuario [nombre=" + nombre + ", entradas=" + entradas + "]";
	}

}
