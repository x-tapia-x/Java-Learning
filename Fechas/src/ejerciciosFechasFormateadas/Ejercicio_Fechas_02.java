package ejerciciosFechasFormateadas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		LocalDate fecha1 = null, fecha2 = null;
		String fecha1S, fecha2S;
		boolean correcto = false;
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
			System.out.print("Otra Fecha (dd/mm/aaaaa): ");
			fecha2S = sc.nextLine();
			try {
				fecha2 = LocalDate.parse(fecha2S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);

		if (fecha1.isBefore(fecha2)) {
			System.out.println(fecha1);
			System.out.println(fecha2);
		} else {
			if (fecha2.isBefore(fecha1)) {
				System.out.println(fecha2);
				System.out.println(fecha1);
			} else {
				System.out.println("Son iguales");
			}
		}
		sc.close();
	}
}
