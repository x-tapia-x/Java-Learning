package Practica_15.Colec_Ejer_03_UsuariosCine;

public class Usuario {
	private String nombre;
	private int entradas;
	private static int entradasDisponibles = 15;

	Usuario() {

	}

	public Usuario(String nombre, int entradas) {
		this.nombre = nombre;
		this.entradas = entradas;
	}

	public boolean comprarEntradas() {
		if (entradasDisponibles - entradas > 0) {
			
			entradasDisponibles -= entradas;
			return true;
		}
		return false;
	}

	public static int getEntradasDisponibles() {
		return entradasDisponibles;
	}

	public static void setEntradasDisponibles(int entradasDisponibles) {
		Usuario.entradasDisponibles = entradasDisponibles;
	}

	@Override
	public String toString() {
		return "Usuario [nombre=" + nombre + ", entradas=" + entradas + "]";
	}

}
