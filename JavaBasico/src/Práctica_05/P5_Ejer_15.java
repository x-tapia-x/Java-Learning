package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, producto;

		do {
			System.out.print("Escibe un número(0-10): ");
			num = sc.nextInt();
		} while (num < 0 || num > 10);

		for (int i = 0; i <= 12; i++) {
			producto = num * i;
			System.out.println(num + " X " + i + " = " + producto);
		}

		sc.close();
	}
}
