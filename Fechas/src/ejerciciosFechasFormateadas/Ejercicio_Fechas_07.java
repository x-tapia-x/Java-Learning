package ejerciciosFechasFormateadas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		long edad;
		LocalDate fechaAct = LocalDate.now();
		LocalDate fechaNac = null;
		String fecha1S;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		boolean correcto = false;
		do {
			System.out.print("Fecha de Nacimiento (dd/mm/aaaa): ");
			fecha1S = sc.nextLine();
			try {
				fechaNac = LocalDate.parse(fecha1S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);

		edad = ChronoUnit.YEARS.between(fechaNac, fechaAct);

		System.out.println("Tienes " + edad + " años");

		sc.close();
	}
}
