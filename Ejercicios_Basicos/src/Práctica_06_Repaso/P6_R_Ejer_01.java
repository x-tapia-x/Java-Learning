package Práctica_06_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P6_R_Ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char letra = ' ', primeraLetra = ' ';
		int cont = 0;
		for (int i = 1; i <= 50; i++) {
			System.out.print("Escribe una letra: ");
			letra = sc.nextLine().charAt(0);

			if (i == 1) {
				primeraLetra = letra;
			}

			if (primeraLetra == letra) {
				cont++;
			}
		}

		System.out.println("La letra '" + letra + "' se repite " + cont + " veces");
		sc.close();
	}
}
