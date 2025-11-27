package Práctica_06_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P6_R_Ejer_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, suma = 0, contCeros = 0;
		do {
			System.out.print("Escribe un número: ");
			number = sc.nextInt();
			if (number == 0) {
				contCeros++;
			}
			suma += number;
		} while (suma <= 100);

		System.out.println("Se han introducido " + contCeros + " ceros");

		sc.close();
	}
}
