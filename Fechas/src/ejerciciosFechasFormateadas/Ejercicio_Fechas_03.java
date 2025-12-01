package ejerciciosFechasFormateadas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dias;
		LocalDate fecha1 = null, fecha2 = null;

		boolean correcto = false;
		String fecha1S;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		do {
			System.out.print("Fecha (dd/mm/aaaa): ");
			fecha1S = sc.nextLine();
			try {
				fecha1 = LocalDate.parse(fecha1S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);

		System.out.println(fecha1);

		System.out.print("Dias trans currido?: ");
		dias = sc.nextInt();

		fecha2 = fecha1.plusDays(dias);
		System.out.println("Fecha transcurridos " + dias + " dias: " + fecha2);
		
		sc.close();
	}
}
