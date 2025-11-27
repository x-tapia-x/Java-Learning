package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_19 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2;
		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();

		System.out.print("Escribe otro número: ");
		num2 = sc.nextInt();

		if (num1 > num2) {
			for (int i = num1; i > num2; i--) {
				System.out.print(i + " > ");
			}
			System.out.print(num2);
		} else if (num1 < num2) {
			for (int i = num1; i < num2; i++) {
				System.out.print(i + " < ");
			}
			System.out.print(num2);
		}

		sc.close();
	}
}
