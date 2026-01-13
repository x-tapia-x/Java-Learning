package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int suma = 0, num, contarCeros = 0;
		while (suma <= 100) {
			System.out.print("Ingresa un número para sumar: ");
			num = sc.nextInt();
			suma += num;
			// System.out.println(suma);
			if (num == 0) {
				contarCeros++;
			}
		}

		System.out.println("Hay " + contarCeros + " ceros");

		sc.close();
	}
}
