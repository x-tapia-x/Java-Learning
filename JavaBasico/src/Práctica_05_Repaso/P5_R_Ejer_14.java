package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		for (int i = (num - 1); i >= 0; i--) {
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}

		sc.close();
	}
}
