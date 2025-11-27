package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, primero, segundo, tercero;

		do {
			System.out.print("Escribe un número(de tres cifras): ");
			number = sc.nextInt();
		} while (number <= 99 || number > 999);

		System.out.println("Número introducido: " + number);

		primero = number % 10;
		segundo = (number / 10) % 10;
		tercero = number / 100;

		System.out.println("Número invertido: " + primero + "" + segundo + "" + tercero);

		sc.close();
	}
}
