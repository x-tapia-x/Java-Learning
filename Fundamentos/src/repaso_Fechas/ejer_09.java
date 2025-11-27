package repaso_Fechas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejer_09 {
	public static void main(String[] args) {

		LocalDate fecha = LocalDate.of(2025, 11, 3);
		DateTimeFormatter f = DateTimeFormatter.ofPattern("d MMM yy");
		System.out.println(fecha.format(f));

	}
}
