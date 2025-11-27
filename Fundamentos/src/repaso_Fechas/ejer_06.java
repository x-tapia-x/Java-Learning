package repaso_Fechas;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ejer_06 {
	public static void main(String[] args) {

		LocalTime hora = LocalTime.of(14, 30);
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm a");
		System.out.println(hora.format(formato));

	}
}
