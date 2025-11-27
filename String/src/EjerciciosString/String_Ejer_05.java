package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String cadena1, cadena2, cadena3;
		boolean continuar;
		do {
			System.out.print("Cadena 1: ");
			cadena1 = sc.nextLine();
			System.out.print("Cadena 2: ");
			cadena2 = sc.nextLine();
			System.out.print("Cadena 3: ");
			cadena3 = sc.nextLine();

			if (cadena1.compareToIgnoreCase(cadena2) < 0) {
				if (cadena1.compareToIgnoreCase(cadena3) < 0) {
					System.out.println(cadena1);
					if (cadena2.compareToIgnoreCase(cadena3) < 0) {
						System.out.println(cadena2);
						System.out.println(cadena3);
					} else {
						System.out.println(cadena3);
						System.out.println(cadena2);
					}
				} else {
					System.out.println(cadena3);
					if (cadena2.compareToIgnoreCase(cadena1) < 0) {
						System.out.println(cadena2);
						System.out.println(cadena1);
					} else {
						System.out.println(cadena1);
						System.out.println(cadena2);
					}
				}
			} else {
				if (cadena2.compareToIgnoreCase(cadena3) < 0) {
					System.out.println(cadena2);
					if (cadena1.compareToIgnoreCase(cadena3) < 0) {
						System.out.println(cadena1);
						System.out.println(cadena3);
					} else {
						System.out.println(cadena3);
						System.out.println(cadena1);
					}
				} else {
					System.out.println(cadena3);
					if (cadena2.compareToIgnoreCase(cadena1) < 0) {
						System.out.println(cadena2);
						System.out.println(cadena1);
					} else {
						System.out.println(cadena1);
						System.out.println(cadena2);
					}
				}
			}
			System.out.print("Quieres continuar? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);

		System.out.println("");

		sc.close();
	}

}
