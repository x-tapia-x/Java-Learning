package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char letra, primeraLetra = ' ';
		int cont = 0;

		for (int i = 1; i <= 50; i++) {
			System.out.print("Escribe la letra Nº" + i + ": ");
			letra = sc.nextLine().charAt(0);
			if (i == 1) {
				primeraLetra = letra;
			} else {
				if (primeraLetra == letra) {
					cont++;
				}
			}
		}
		System.out.println("La letra " + primeraLetra + " se repite " + cont + " veces");

		sc.close();
	}
}
