package paquetes_y_excepciones;

import java.util.Locale;
import java.util.Scanner;

public class pye_Ejer_02 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		/*
		 * 2. Lee dos cadenas. Haz una función que devuelva el número de veces que la
		 * primera está incluida en la segunda. Devuelve una excepción propia si
		 * cualquiera de las dos está vacía.
		 */

		String cadena1, cadena2;
		System.out.print("Escribe una cadena: ");
		cadena1 = sc.nextLine();
		System.out.print("Escribe otra  cadena: ");
		cadena2 = sc.nextLine();
		int numVeces;
		try {
			numVeces = numeroVeces(cadena1, cadena2);
			System.out.println(numVeces);
		} catch (pye_Ejer_02_cadenaVacia e) {
			System.out.println("Una de las cadenas está vacía");
		}
		sc.close();
	}

	public static int numeroVeces(String cadena1, String cadena2) throws pye_Ejer_02_cadenaVacia {
		int veces = 0;
		if (cadena1.isEmpty() || cadena2.isEmpty()) {
			throw new pye_Ejer_02_cadenaVacia("Cadena vacia");
		}
		int tamaño1 = cadena1.length();
		int pos = 0, posicion;
		while (cadena2.indexOf(cadena1, pos) >= 0) {
			posicion = cadena2.indexOf(cadena1, pos);
			pos = posicion + tamaño1;
			veces++;
		}
		return veces;
	}
}
