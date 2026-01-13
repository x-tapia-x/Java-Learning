package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number;
		System.out.print("Escribe un número: ");
		number = sc.nextInt();
		while (number != 0) {
			if (number > 0) {
				System.out.println("Es positivo");
			} else {
				System.out.println("Es negativo");
			}
			System.out.print("Escribe un número: ");
			number = sc.nextInt();
		}

		sc.close();
	}
}
