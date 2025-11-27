package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number;
		System.out.print("Escribe un número: ");
		number = sc.nextInt();
		while (number > 0) {
			number--;
			if (number == 0) {
				System.out.print(number);
			} else {
				if (number % 2 == 0) {
					System.out.print(number + " --> ");
				}
			}
		}

		sc.close();
	}
}
