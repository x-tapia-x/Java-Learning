package Ejer_07_Viajes_Clases;

public class Viaje {
	private String originCity, destinationCity, code;
	private int plazas;
	private double importe;
	private int reservas;

	private static int viajes = 0;
	private static double recaudacion = 0;

	public Viaje(String originCity, String destinationCity, int plazas, double importe) {
		this.originCity = originCity;
		this.destinationCity = destinationCity;
		this.plazas = plazas;
		this.importe = importe;
		this.reservas = 0;

		viajes++;

		code = generarCodigo(this.originCity, this.destinationCity, viajes);
	}

	private String generarCodigo(String origen, String destino, int viajes) {
		String cod;
		origen = origen.toUpperCase();
		destino = destino.toUpperCase();
		cod = origen.substring(0, 2) + destino.substring(0, 2) + viajes;
		return cod;
	}

	public double reservarPlazas(int numPlazasAdultos, int numPlazasNiños) {
		double precio = 0;
		int numPlazas = numPlazasAdultos + numPlazasNiños;
		if (plazas - (reservas + numPlazas) >= 0) {
			precio = numPlazasAdultos * importe + (numPlazasNiños * importe * 0.8);
			reservas += numPlazas;
			recaudacion += precio;
			return precio;
		}
		return 0;
	}

	public static double getRecaudacion() {
		return recaudacion;
	}

	public boolean modificarPlazas(int newPlazas) {
		if (newPlazas >= reservas) {
			plazas = newPlazas;
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return "Viaje [originCity=" + originCity + ", destinationCity=" + destinationCity + ", code=" + code
				+ ", plazas=" + plazas + ", importe=" + importe + ", reservas=" + reservas + "]";
	}

}
