package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, suma = 0, cont = 0;

		System.out.print("Ingresa un número: ");
		number = sc.nextInt();

		while (number > 0) {
			suma += number;
			cont++;
			System.out.print("Ingresa un número: ");
			number = sc.nextInt();
		}

		System.out.println("Media es: " + (suma / cont));

		sc.close();
	}
}
