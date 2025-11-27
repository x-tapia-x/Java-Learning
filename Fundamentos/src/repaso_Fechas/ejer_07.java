package repaso_Fechas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ejer_07 {
	public static void main(String[] args) {
		
		String fechaStr = "15/12/25";
		LocalDate fecha = LocalDate.parse(fechaStr, DateTimeFormatter.ofPattern("dd/LL/yy"));
		System.out.println(fecha.getMonthValue());
		
	}
}
