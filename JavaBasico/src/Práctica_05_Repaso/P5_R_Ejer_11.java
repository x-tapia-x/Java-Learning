package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class P5_R_Ejer_11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numAlea, contPares = 0, contImpares = 0;

		for (int i = 1; i <= 100; i++) {
			Random r = new Random();
			numAlea = r.nextInt(10000);
			System.out.println("Numero " + i + ": " + numAlea);

			if (numAlea % 2 == 0) {
				contPares++;
			} else {
				contImpares++;
			}
		}

		System.out.println("Pares: " + contPares);
		System.out.println("Impares: " + contImpares);

		sc.close();
	}
}
