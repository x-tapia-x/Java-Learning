package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		System.out.print("Escribe un número(0-10): ");
		num = sc.nextInt();

		if (num < 0 || num > 10) {
			System.out.println("Número no valido");
		} else {
			for (int i = 0; i <= 12; i++) {
				System.out.println(num + " x " + i + " = " + (num * i));
			}
		}
		sc.close();
	}
}
