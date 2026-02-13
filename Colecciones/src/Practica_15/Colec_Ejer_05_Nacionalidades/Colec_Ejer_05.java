package Practica_15.Colec_Ejer_05_Nacionalidades;

import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_05 {
	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static HashMap<String, Integer> nacionalidades = new HashMap<String, Integer>();

	public static void main(String[] args) {
		String nacionalidad;
		Integer cont;

		do {
			System.out.print("Nacionalidad: ");
			nacionalidad = sc.nextLine();
			nacionalidad = nacionalidad.toUpperCase();
			if (!nacionalidad.equalsIgnoreCase("FIN")) {
				if (nacionalidades.containsKey(nacionalidad)) {
					cont = nacionalidades.get(nacionalidad);
					nacionalidades.put(nacionalidad, ++cont);
				} else {
					nacionalidades.put(nacionalidad, 1);
				}
			}
		} while (!nacionalidad.equalsIgnoreCase("FIN"));

		for (String nac : nacionalidades.keySet()) {
			System.out.println(nac + ": " + nacionalidades.get(nac));
		}
	}

}
