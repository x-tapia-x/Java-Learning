package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_08_B {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		boolean continuar;
		String c1, c2, cMayor, cMenor;
		int tamaño1, tamaño2, posicion;
		do {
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
			posicion = cMayor.indexOf(cMenor, 0);
			if (posicion >= 0) {
				System.out.println("Se ha encontrado en la posicion: " + posicion);
			} else {
				System.out.println("No se ha encontrado '" + cMenor + "' en '" + cMayor + "'");
			}
			System.out.print("Quieres continuar? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);
		sc.close();

	}

}
