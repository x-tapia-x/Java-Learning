package repaso_Fechas;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ejer_04 {
	public static void main(String[] args) {

		LocalDate inicio = LocalDate.of(2025, 1, 1);
		LocalDate fin = LocalDate.of(2025, 1, 10);
		System.out.println(ChronoUnit.DAYS.between(inicio, fin));

	}
}
