package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, nulos = 0, pares = 0, impares = 0;
		for (int i = 1; i <= 100; i++) {
			System.out.print(i + ". " + "Ingresa un número: ");
			number = sc.nextInt();
			if (number == 0) {
				nulos++;
			} else if (number % 2 == 0) {
				pares++;
			} else {
				impares++;
			}
		}
		System.out.println("Pares --> " + pares);
		System.out.println("Impares --> " + impares);
		System.out.println("Nulos --> " + nulos);
		sc.close();
	}
}
