package ejercicioGymnasio;

public class Resto extends Socio {
	private static int restos;

	public Resto(String nombre, String apellidos, int teléfono, String fechaNac) {
		super(nombre, apellidos, "P" + restos, teléfono, fechaNac);
		// TODO Auto-generated constructor stub
	}

}
