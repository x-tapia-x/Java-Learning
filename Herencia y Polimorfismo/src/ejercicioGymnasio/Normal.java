package ejercicioGymnasio;

public class Normal extends Socio {
	private static int normales;
	private static final double PrecioMenos30Secs = 6, PrecioMenos1Min = 9, PrecioMas1Min = 12;

	public Normal(String nombre, String apellidos, int teléfono, String fechaNac) {
		super(nombre, apellidos, "N" + (++normales), teléfono, fechaNac);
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
