package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_05_other {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, c100, l50, x10, v5, i1;

		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		c100 = num / 100;
		l50 = (num % 100) / 50;
		x10 = ((num % 100) % 50) / 10;
		v5 = (((num % 100) % 50) % 10) / 5;
		i1 = ((((num % 100) % 50) % 10) % 5) / 1;

		int r100 = num % 100;

		if (c100 > 0) {

			System.out.println("Resto: " + r100);
			for (int j = 1; j <= c100; j++) {
				System.out.print("C");
			}
			
			if (r100 % 4 == 0) {
				System.out.println("XL");
			}
			System.out.println("");

		}

		if (l50 > 0) {
			for (int j = 1; j <= l50; j++) {
				System.out.print("L");
			}
		}

		if (x10 > 0) {
			for (int j = 1; j <= x10; j++) {
				System.out.print("X");
			}
		}

		if (v5 > 0) {
			for (int j = 1; j <= v5; j++) {
				System.out.print("V");
			}
		}

		if (i1 > 0) {
			for (int j = 1; j <= i1; j++) {
				System.out.print("I");
			}
		}
		// 100 --> c
		// 50 --> L
		// 10 --> X
		// 6 --> VI
		// 5 --> V
		// 4 --> IV
		// 1 --> I

		sc.close();
	}
}
