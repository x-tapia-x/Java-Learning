package repaso_Fechas;

import java.time.LocalDate;

public class ejer_03 {
	public static void main(String[] args) {

		LocalDate fecha1 = LocalDate.of(2020, 1, 1);
		LocalDate fecha2 = LocalDate.of(2025, 1, 1);
		System.out.println(fecha1.isBefore(fecha2));

	}
}
