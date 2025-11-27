package ejercicios_Excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Excepciones_Ejer_02 {

	static Scanner sc;

	public static void main(String[] args) {
		sc = new Scanner(System.in);
		LocalDate fecha;
		fecha = pedirFecha();
		System.out.println(fecha);
		// DateTimeParseException
	}

	public static LocalDate pedirFecha() {
		LocalDate fecha = null;
		boolean correcto = false;
		do {
			DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yy");
			String fechaS;
			System.out.print("Escribe una fecha(dd/mm/aa): ");
			fechaS = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaS, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				// sc.nextLine();
				System.out.println("Error al ingresar la fecha");
			}
		} while (!correcto);
		return fecha;
	}

}
