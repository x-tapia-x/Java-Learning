package Practica_15.Colec_Ejer_06;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_06 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static HashSet<String> instrumentos = new HashSet<String>();

	public static void main(String[] args) {
		String instrumento;

		do {
			System.out.print("Nacionalidad: ");
			instrumento = sc.nextLine();
			instrumento = instrumento.toUpperCase();
			if (!instrumento.equalsIgnoreCase("FIN")) {
				if (instrumentos.contains(instrumento)) {
					System.out.println("Ya existe");
				} else {
					if (instrumentos.add(instrumento)) {
						System.out.println("Instrumento añadido");
					} else {
						System.out.println("No se ha podido añadire");
					}
				}
			}
		} while (!instrumento.equalsIgnoreCase("FIN"));
		for (String i : instrumentos)
			System.out.println(i);
	}
}
