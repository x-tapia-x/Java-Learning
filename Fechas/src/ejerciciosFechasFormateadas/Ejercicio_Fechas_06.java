package ejerciciosFechasFormateadas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String diaSemana;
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

		diaSemana = fechaNac.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
		System.out.println("Has nacido el dia: " + diaSemana);
		sc.close();
	}
}
