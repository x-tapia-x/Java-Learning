package ejercicios_Excepciones;

import java.util.Scanner;

public class Excepciones_Ejer_04 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		String DNI;
		System.out.print("DNI: ");
		DNI = sc.nextLine();
		if (validarDNI(DNI)) {
			System.out.println(DNI);
		} else {
			System.out.println("Error en el formato");
		}
	}

	public static boolean validarDNI(String DNI) {
		int longitud = DNI.length();
		if (longitud != 9) {
			return false;
		}
		char letra = DNI.charAt(longitud - 1);
		letra = Character.toUpperCase(letra);
		if (letra < 'A' && letra > 'Z') {
			return false;
		}
		String numero = DNI.substring(0, longitud - 1);
		int num = 0;
		try {
			num = Integer.parseInt(numero);
		} catch (NumberFormatException e) {
			return false; // Por qué si comento esto igual da el error 
		}

		String letrasDNI = "TRWAGMYFPDXBNJZSQVHLCKE";

		int pos = num % 23;
		char letraDNI = letrasDNI.charAt(pos);

		if (letraDNI != letra) {
			return false;
		}
		return true;
	}
}
