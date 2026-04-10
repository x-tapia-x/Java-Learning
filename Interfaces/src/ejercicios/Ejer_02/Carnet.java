package ejercicios.Ejer_02;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Carnet implements Caducable {
	String DNI;
	LocalDate fechaVencimiento;

	public Carnet(String DNI, String fVencimiento) {
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		this.DNI = DNI;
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

	@Override
	public long diasCaducar() {
		return ChronoUnit.DAYS.between(fechaVencimiento, LocalDate.now());
	}

	public String getDNI() {
		return DNI;
	}

}
