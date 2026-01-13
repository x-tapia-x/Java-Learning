package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, cont = 0;
		System.out.print("Escribe un número: ");
		number = sc.nextInt();
		while (number >= 0) {
			cont++;
			System.out.print("Escribe un número: ");
			number = sc.nextInt();
		}
		System.out.println("Se han introducido " + cont + " números");

		sc.close();
	}
}
