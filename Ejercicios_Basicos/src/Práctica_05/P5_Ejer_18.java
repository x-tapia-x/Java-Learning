package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, mayor = 0;
		for (int i = 0; i < 5; i++) {
			System.out.print("Escribe un número: ");
			num = sc.nextInt();
			if (num > mayor) {
				mayor = num;
			}
		}
		System.out.println("Número mayor: " + mayor);

		sc.close();
	}
}
