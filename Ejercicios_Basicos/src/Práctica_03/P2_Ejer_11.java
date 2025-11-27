package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, primer, segundo, tercero;

		System.out.print("Escribe un número: ");
		number = sc.nextInt();

		if (number > 9999) {
			System.out.println("Error, codigo no válido");
		} else {
			primer = number / 1000;
			segundo = 0;
			segundo = (number / 100) % 10;
			tercero = number % 100;
			System.out.println("PROVINCIA \t\t " + primer);
			System.out.println("TIPO DE OPERACION \t " + segundo);
			System.out.println("NÚMERO DE OPERACIÓN \t " + tercero);
		}
		sc.close();
	}
}
