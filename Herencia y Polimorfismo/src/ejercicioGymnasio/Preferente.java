package ejercicioGymnasio;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Preferente extends Socio {
	private static int socios;
	private static final double CuotaMensual = 10, PrecioEntrada = 2;

	public Preferente(String nombre, String apellidos, int teléfono, String fechaNac) {
		super(nombre, apellidos, "P" + (++socios), teléfono, fechaNac);
	}

	public double calcularImportePagar(long tiempoEntSal) {
		return 2;
	}
	
	public double cobrarMensualidad() {
		return CuotaMensual + super.cobrarMensualidad();
	}
}
