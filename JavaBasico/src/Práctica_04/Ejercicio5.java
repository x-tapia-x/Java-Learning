package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int año;

		System.out.print("Escribe un año: ");
		año = sc.nextInt();

		if (año % 4 == 0) {
			if (año % 100 == 0 && año % 400 != 0) {
				// Si es M100 y no M400
				System.out.println("No lo es");
			} else {
				// Si no es M100 ni tampoco de 400
				// Si es M100 y tambien de 400
				// si no es M100 y si M400
				System.out.println("Lo es");
			}
		} else {
			System.out.println("No es bisiesto");
		}
		sc.close();
	}
}
