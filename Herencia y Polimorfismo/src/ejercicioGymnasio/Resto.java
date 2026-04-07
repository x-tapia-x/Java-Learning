package ejercicioGymnasio;

public class Resto extends Socio {
	private static int restos;
	private static final double PrecioMenos30Secs = 6, PrecioMenos1Min = 9, PrecioMas1Min = 12;

	public Resto(String nombre, String apellidos, int teléfono, String fechaNac) {
		super(nombre, apellidos, "P" + restos, teléfono, fechaNac);
		// TODO Auto-generated constructor stub
	}

	public double calcularImportePagar(long tiempoEntSal) {
		if (tiempoEntSal < 30) {
			return PrecioMenos30Secs;
		}
		if (tiempoEntSal < 60) {
			return PrecioMenos1Min;
		}
		return PrecioMas1Min;
	}

}
