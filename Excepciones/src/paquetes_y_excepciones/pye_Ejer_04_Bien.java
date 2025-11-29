package paquetes_y_excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pye_Ejer_04_Bien {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		String cadena;
		// System.out.println("Cadena: ");
		// cadena = sc.nextLine();

		 cadena = "Yo nací el 11253a2329/02/1998123/0372004";
		// cadena = "Yo nací el 11253a23290372004";
		// cadena = "Yo nací el 11253a2329/02/1998123";
		LocalDate fecha = extraerFecha(cadena);

	}

	public static LocalDate extraerFecha(String cadena) {
		LocalDate fecha = null;
		String fechaText;
		
		
		if (cadena.matches(".*[0-3][0-9]/[0-1][0-9]/[0-9]{4}.*")) {
			System.out.println("Bien");
			fechaText = extraerTextoFecha(cadena);
			System.out.println(fechaText);

		} else {
			System.out.println("NO HA ENCONTRADO NADA");
		}
		return fecha;
	}

	public static String extraerTextoFecha(String cadena) {
		String textoFecha = "";
		String patFecha = "nn/nn/nnnn";
		String controlarPat = "";
		int j = 0;

		for (int i = 0; i < cadena.length(); i++) {
			if (j >= patFecha.length()) {
				break;
			}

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
		}
		return textoFecha;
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
