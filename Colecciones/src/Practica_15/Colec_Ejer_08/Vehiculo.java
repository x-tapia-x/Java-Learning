package Practica_15.Colec_Ejer_08;

public class Vehiculo {
	private String matricula, modelo, marca;
	private int añoMatricula, categoria;
	private boolean alquilado;
	private double ganancias;

	public static int vehiculosAlq;
	private static double gananciasTotales;

	public Vehiculo() {
	}

	public Vehiculo(String matricula) {
		this.matricula = matricula;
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
		double precio = 0;
		if (categoria == 1) {
			if (dias <= 2) {
				precio = dias * 45;
			} else {
				precio = dias * 30;
			}
		} else {
			if (dias <= 2) {
				precio = dias * 50;
			} else {
				precio = dias * 40;
			}
		}
		alquilado = true;
		ganancias += precio;
		gananciasTotales += precio;
		vehiculosAlq++;
		return precio;
	}

	public boolean devolverVehiculo() {
		if (!alquilado)
			return false;
		alquilado = false;
		vehiculosAlq--;
		return true;
	}

	public void infoVehiculo() {
		System.out.println("Matricula: " + matricula);
		System.out.println("Modelo: " + modelo);
		System.out.println("Marca: " + marca);
		System.out.println("Año Matricula: " + añoMatricula);
		System.out.println("Categoria: " + categoria);
		System.out.println("Está alquilado: " + alquilado);
	}

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", modelo=" + modelo + ", marca=" + marca + ", añoMatricula="
				+ añoMatricula + ", categoria=" + categoria + ", alquilado=" + alquilado + ", ganancias=" + ganancias
				+ "]";
	}

	public String getMatricula() {
		return matricula;
	}

	public static double getGananciasTotales() {
		return gananciasTotales;
	}

	public static int getVehiculosAlq() {
		return vehiculosAlq;
	}

}
