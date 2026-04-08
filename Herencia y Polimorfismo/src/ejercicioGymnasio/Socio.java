package ejercicioGymnasio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public abstract class Socio {
	String nombre, apellidos, codSocio;
	int teléfono;
	double importeTotal;
	LocalDate fechaNacimiento;
	LocalTime entrada;
	int asistencias;
	long tiempoEstancia;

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

	public boolean entrarGimnasio() {
		if (entrada != null) {
			return false;
		}
		entrada = LocalTime.now();
		return true;
	}

	public boolean salirGimnasio() {
		if (entrada == null) {
			return false;
		}
		double importePagar;
		LocalTime salida = LocalTime.now();
		long tiempoEntSal = ChronoUnit.SECONDS.between(entrada, salida);
		tiempoEstancia += tiempoEntSal;
		asistencias++;
		// preguntar una asistencia solo se suma cuando el socio YA ha salido del GYM o
		// cuando ha entrado
		entrada = null;
		importePagar = calcularImportePagar(tiempoEntSal);
		importeTotal += importePagar;
		return true;
	}

	public abstract double calcularImportePagar(long tiempoEntSal);

	public double cobrarMensualidad() {
		double importePagar;
		long edad = ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now());
		importePagar = importeTotal;
		if (edad > 60) {
			importePagar -= importeTotal * 0.6;
		}
		tiempoEstancia = 0;
		importeTotal = 0;
		return importePagar;
	}

	public String getCodSocio() {
		return codSocio;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public int getTeléfono() {
		return teléfono;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	@Override
	public String toString() {
		return "Socio [nombre=" + nombre + ", apellidos=" + apellidos + ", codSocio=" + codSocio + ", teléfono="
				+ teléfono + ", importeTotal=" + importeTotal + ", fechaNacimiento=" + fechaNacimiento + ", entrada="
				+ entrada + ", asistencias=" + asistencias + ", tiempoEstancia=" + tiempoEstancia + "]";
	}
}
