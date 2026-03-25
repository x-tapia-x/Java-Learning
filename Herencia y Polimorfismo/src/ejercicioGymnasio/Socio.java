package ejercicioGymnasio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public abstract class Socio {
	String nombre, apellidos, codSocio;
	int teléfono;
	LocalDate fechaNacimiento;

	public Socio(String nombre, String apellidos, String codSocio, int teléfono, String fechaNac) {
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.codSocio = codSocio;
		this.teléfono = teléfono;
		// try {
		this.fechaNacimiento = LocalDate.parse(fechaNac, patron);
		// } catch (DateTimeParseException e) {
		// }
	}

//	public abstract String generarCodigoSocio();
}
