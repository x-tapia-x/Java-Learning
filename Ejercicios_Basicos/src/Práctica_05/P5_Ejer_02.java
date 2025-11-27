package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		int number;

		System.out.print("Introduce un número: ");
		number = sc.nextInt();

		while (number != 0) {
			if (number > 0) {
				System.out.println(" --> " + number + " es Positvo");
			} else {
				if (number < 0) {
					System.out.println(" --> " + number + " es Negativo");
				} else {
					System.out.println("Hasta luego!");
				}
			}
			if(number != 0) {
				System.out.print("Introduce un número: ");
				number = sc.nextInt();
			}
		}
		;
		sc.close();
	}
}
