package repaso_Fechas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejer_05 {
	public static void main(String[] args) {
		
		LocalDate fecha = LocalDate.of(2025, 11, 23);
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/LL/yy");
		System.out.println(fecha.format(formato));
		
	}
}
