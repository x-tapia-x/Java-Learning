package ejerciciosFechasFormateadas;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class Ejercicio_Fechas_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		long dias;
		LocalDate fecha1 = null, fecha2 = null, fchaMayor = null, fchaMenor = null;

		boolean correcto = false;
		String fecha1S, fecha2S;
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

		correcto = false; // se vuelve a inicializar correcto para el siguiente bucle
		do {
			System.out.print("Otra Fecha (dd/mm/aaaa): ");
			fecha2S = sc.nextLine();
			try {
				fecha2 = LocalDate.parse(fecha2S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);

		System.out.println(ChronoUnit.DAYS.between(fecha1, fecha2));

		if (fecha1.isAfter(fecha2)) {
			fchaMenor = fecha2;
			fchaMayor = fecha1;
		} else {
			fchaMenor = fecha1;
			fchaMayor = fecha2;
		}
		dias = ChronoUnit.DAYS.between(fchaMenor, fchaMayor);
		System.out.println("Hay " + dias + " dias entre la fecha " + fchaMenor + " y " + fchaMayor);

		sc.close();
	}
}
