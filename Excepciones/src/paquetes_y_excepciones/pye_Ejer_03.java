package paquetes_y_excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Random;
import java.util.Scanner;

public class pye_Ejer_03 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		/*
		 * 3. Haz un juego interactivo donde el ordenador genera una fecha secreta y el
		 * usuario trata de averiguarla. El usuario va haciendo preguntas en las que
		 * indica una fecha y el ordenador responde si la fecha secreta es mayor o menor
		 * que la introducida. El juego termina cuando se averigua la fecha. Los casos
		 * en los que el usuario no introduzca una fecha con un formato válido deben
		 * manejarse con excepciones.
		 */

		LocalDate fechaAleatoria = generarFecha();
		// System.out.println(fechaAleatoria);
		boolean acertado = false;
		do {
			LocalDate fechaIngresada = pedirFecha();
			if (fechaAleatoria.isAfter(fechaIngresada)) {
				System.out.println("Está Después");
			} else {
				if (fechaAleatoria.isBefore(fechaIngresada)) {
					System.out.println("Está antes");
				} else {
					System.out.println("En hora buena, has hacertado");
					acertado = true;
				}
			}
		} while (!acertado);
	}

	public static LocalDate generarFecha() {
		LocalDate fecha = null;

		Random r = new Random();

		String fechaString;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("d/L/yyyy");

		// int año = r.nextInt(10000);
		// int año = r.nextInt(1500) + 1500;
		// int año = r.nextInt(100) + 1930;
		int año = r.nextInt(35) + 1990;
		int mes = r.nextInt(12) + 1;

		int dia = 0;
		switch (mes) {
		case 4:
		case 6:
		case 9:
		case 11:
			dia = r.nextInt(30) + 1;
			break;
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			dia = r.nextInt(31) + 1;
			break;
		case 2:
			if (esBisiesto(año)) {
				dia = r.nextInt(29) + 1;
			} else {
				dia = r.nextInt(38) + 1;
			}
			break;
		}

		fechaString = dia + "/" + mes + "/" + año;

		fecha = LocalDate.parse(fechaString, patronFecha);
		patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		fechaString = patronFecha.format(fecha);
		fecha = LocalDate.parse(fechaString, patronFecha);
		return fecha;
	}

	public static LocalDate pedirFecha() {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		String fechaString;
		boolean correcto = false;
		do {
			System.out.print("Anota una fecha: ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Formato de fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static boolean esBisiesto(int año) {
		if (año % 4 == 0) {
			if (año % 100 == 0 && año % 400 != 0) {
				return false;
			}
		} else {
			return false;
		}
		return true;
	}

}


