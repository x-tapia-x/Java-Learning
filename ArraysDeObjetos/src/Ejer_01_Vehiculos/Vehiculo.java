package Ejer_01_Vehiculos;

public class Vehiculo {
	private String matricula, modelo, marca;
	private int añoMatricula, categoria;
	private boolean alquilado;

	public Vehiculo() {
	}

	public Vehiculo(String matricula, String modelo, String marca, int añoMatricula, int categoria) {
		this.matricula = matricula;
		this.modelo = modelo;
		this.marca = marca;
		this.añoMatricula = añoMatricula;
		// FIXME: que hago si la categoria no es 1 ni 2?
		this.categoria = categoria;
	}

	public double alquilarVehiculo(int dias) {
		if (alquilado)
			return 0;
		if (categoria == 1) {
			if (dias <= 2) {
				return dias * 45;
			} else {
				return dias * 30;
			}
		} else {
			if (dias <= 2) {
				return dias * 50;
			} else {
				return dias * 40;
			}
		}
	}

}
