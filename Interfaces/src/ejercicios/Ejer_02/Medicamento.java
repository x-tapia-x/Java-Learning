package ejercicios.Ejer_02;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Medicamento implements Caducable {
	String nombre;
	LocalDate fechaVencimiento;

	public Medicamento(String nombre, String fVencimiento) {
		this.nombre = nombre;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		this.fechaVencimiento = LocalDate.parse(fVencimiento, patron);
	}

	@Override
	public boolean caducado() {
		if (LocalDate.now().isEqual(fechaVencimiento)) {
			return true;
		}
		if (LocalDate.now().isBefore(fechaVencimiento)) {
			return true;
		}
		return false;
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public long diasCaducar() {
		return ChronoUnit.DAYS.between(fechaVencimiento, LocalDate.now());
	}

}
