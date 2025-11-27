package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		long number, division, cifras = 0;

		System.out.print("Ingresa un número: ");
		number = sc.nextLong();

		long divisor = number;
		do {
			division = divisor / 10;
			divisor = division;
			cifras++;
		} while (division != 0);

		System.out.println("Cifras: " + cifras);

		sc.close();
	}
}
