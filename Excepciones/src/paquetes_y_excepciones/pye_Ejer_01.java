package paquetes_y_excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class pye_Ejer_01 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		/*
		 * 1. Lee dos fechas de teclado en formato dd/mm/aa, de manera que la primera
		 * sea menor que la segunda. Controla con excepciones que la fecha sea correcta.
		 * Haz una función que reciba las dos fechas y si son del mismo mes retorna los
		 * días que hay entre ambas, si no retorna los meses que hay entre ambas.
		 */

		LocalDate fecha1 = leerFecha();
		LocalDate fecha2 = leerFecha();
		System.out.println("Diferencia: " + diasOMeses(fecha1, fecha2));
	}

	public static LocalDate leerFecha() {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		String fechaString;
		boolean correcto = false;
		do {
			System.out.println("Anota una fecha: ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static long diasOMeses(LocalDate fecha1, LocalDate fecha2) {
		if (fecha1.getMonth() == fecha2.getMonth()) {
			return Math.abs(ChronoUnit.DAYS.between(fecha1, fecha2));
		} else {
			return Math.abs(ChronoUnit.MONTHS.between(fecha1, fecha2));
		}

		// return meses;
	}
}
