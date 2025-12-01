package paquetes_y_excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class pye_Ejer_04_MasOptimizado {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		String cadena;
		// cadena = "Yo nací el 115/12/2003 amigos";
		// cadena = "Yo nací el 115/12/2003 amigos 12/12/2004";
		cadena = "Yo nací el ";

		LocalDate fecha = null;
		try {
			if (!cadena.matches(".*[0-3][0-9]/[0-1][0-9]/[0-9]{4}.*")) {
				throw new pye_Ejer_04_NingunaFecha("Patron no coincide");
			}
			fecha = extraerTextoFecha(cadena);
			System.out.println(fecha);
		} catch (pye_Ejer_04_MuchasFechas e) {
			System.out.println("Se han encontrado muchas fechas");
			System.out.println("Mensaje Excepcion: " + e.getMessage());
		} catch (pye_Ejer_04_NingunaFecha e) {
			System.out.println("No se ha encontrado ninguna fecha");
			System.out.println("Mensaje Excepcion: " + e.getMessage());
		}
	}

	public static LocalDate extraerTextoFecha(String cadena) throws pye_Ejer_04_MuchasFechas, pye_Ejer_04_NingunaFecha {
		// pye_Ejer_04_NingunaFecha {
		LocalDate fecha = null;
		String textoFecha = "";
		String stringFecha = "";
		int contFechas = 0;

		for (int i = 0; i < cadena.length() - 9; i++) {
			textoFecha = cadena.substring(i, i + 10);
			if (verificarFecha(textoFecha)) {
				stringFecha = textoFecha;
				contFechas++;
				if (contFechas > 1) {
					throw new pye_Ejer_04_MuchasFechas("1. Hay muchas fechas");
				}
			}
		}
		if (contFechas == 0) {
			throw new pye_Ejer_04_NingunaFecha("2. No se ha encontrado ninguna fecha");
		}
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		fecha = LocalDate.parse(stringFecha, patronFecha);
		return fecha;
	}

	static boolean verificarFecha(String textFecha) {
		LocalDate fecha;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		try {
			fecha = LocalDate.parse(textFecha, patronFecha);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}
}