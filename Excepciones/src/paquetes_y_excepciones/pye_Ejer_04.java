package paquetes_y_excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pye_Ejer_04 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		String cadena;
		// System.out.println("Cadena: ");
		// cadena = sc.nextLine();
		cadena = "Yo nací el 1a29/02/1998123/0372004";
		// cadena = "Yo nací el 1a29/02/1998123/03/2004a";
		// cadena = "Yo nací el 11253a23290372004";
		// cadena = "Yo nací el 11253a2329/02/1998123";

		LocalDate fecha = null;
		if (cadena.matches(".*[0-3][0-9]/[0-1][0-9]/[0-9]{4}.*")) {
			try {
				fecha = extraerTextoFecha(cadena);
				System.out.println(fecha);
			} catch (pye_Ejer_04_MuchasFechas e) {
				System.out.println("Se han encontrado muchas fechas");
				System.out.println("Mensaje Excepcion: " + e.getMessage());
			} catch (pye_Ejer_04_NingunaFecha e) {
				System.out.println("No se ha encontrado ninguna fecha");
				System.out.println("Mensaje Excepcion: " + e.getMessage());
			}
		} else {
			System.out.println("NO SE HA ENCONTRADO NADA");
		}
	}

	public static LocalDate extraerTextoFecha(String cadena) throws pye_Ejer_04_MuchasFechas, pye_Ejer_04_NingunaFecha {
		LocalDate fecha;
		String textoFecha = "";
		String primeraFecha = "";
		String patFecha = "nn/nn/nnnn";
		String controlarPat = "";
		int contFechas = 0;
		int j = 0;

		for (int i = 0; i < cadena.length(); i++) {
			char caracter = cadena.charAt(i);
			char carPat = patFecha.charAt(j);

			if (carPat == 'n') {
				if (Character.isDigit(caracter)) {
					textoFecha += caracter;
					controlarPat += carPat;
					j++;
					if (!verificar(textoFecha, controlarPat)) {
						i -= controlarPat.length();
						textoFecha = "";
						controlarPat = "";
						j = 0;
					}
				} else {
					// creo que ya no es necesario
					i -= controlarPat.length();
					textoFecha = "";
					controlarPat = "";
					j = 0;
				}
			} else {
				if (caracter == '/') {
					textoFecha += caracter;
					controlarPat += carPat;
					j++;
				} else {
					i -= controlarPat.length();
					textoFecha = "";
					controlarPat = "";
					j = 0;
				}
			}
			if (j >= patFecha.length()) {
				contFechas++;
				if (contFechas > 1) {
					break;
				}
				primeraFecha = textoFecha;
				textoFecha = "";
				controlarPat = "";
				j = 0;
			}
		}

		if (contFechas > 1) {
			throw new pye_Ejer_04_MuchasFechas("1. Más de una fecha");
		} else {
			if (primeraFecha.length() == patFecha.length()) {
				DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
				try {
					fecha = LocalDate.parse(primeraFecha, patronFecha);
					return fecha;
				} catch (DateTimeParseException e) {
					throw new pye_Ejer_04_NingunaFecha("2. Ninguna fecha");
				}
			} else {
				// este error no deberia salir ya que antes de entrar a la funcion supuestmante
				// hemos comprobado que haya una fecha
				throw new pye_Ejer_04_NingunaFecha("3. Ninguna fecha");
			}
		}
	}

	public static boolean verificar(String textFecha, String patron) {
		boolean correcto = false;
		for (int i = 0; i < textFecha.length(); i++) {
			char carPat = patron.charAt(i);
			char caracter = textFecha.charAt(i);
			if (carPat == 'n') {
				if (caracter <= '9' && caracter >= '0') {
					correcto = true;
				}
			} else {
				if (caracter == '/') {
					correcto = true;
				}
			}
		}
		return correcto;
	}

}
