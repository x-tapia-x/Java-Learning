package ejercicioGymnasio;

public class Preferente extends Socio {
	private static int socios;
	private static final double CuotaMensual = 10, PrecioEntrada = 2;

	public Preferente(String nombre, String apellidos, int teléfono, String fechaNac) {
		super(nombre, apellidos, "P" + socios, teléfono, fechaNac);
		// TODO Auto-generated constructor stub
	}

}
