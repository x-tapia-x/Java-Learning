package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		boolean continuar;
		String c1, c2, cMayor, cMenor, cadenaFinal;
		int tamaño1, tamaño2, posicion, pTermina, cont;
		do {
			posicion = 0;
			pTermina = 0;
			cont = 0;
			System.out.print("Escribe una cadena: ");
			c1 = sc.nextLine();
			System.out.print("Escribe otra cadena: ");
			c2 = sc.nextLine();

			tamaño1 = c1.length();
			tamaño2 = c2.length();
			if (tamaño1 > tamaño2) {
				cMayor = c1;
				cMenor = c2;
			} else {
				cMayor = c2;
				cMenor = c1;
			}
			// julianacomeunabananaconana
			// Juliana come una banana con Ana

			do {
				posicion = cMayor.indexOf(cMenor, pTermina);
				if (posicion >= 0) {
					pTermina = posicion + cMenor.length();
					cont++;
					// System.out.println("Posicion: " + posicion);
					// System.out.println("Termina: " + pTermina);
				}
			} while (posicion >= 0);
			System.out.println("La cadena '" + cMenor + "' se repite " + cont + " veces");
			cadenaFinal = cMayor.replace(cMenor, cMenor.toUpperCase());
			System.out.println("Cadena Final: " + cadenaFinal);

			System.out.print("Quieres continuar? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);
		sc.close();
	}

}
