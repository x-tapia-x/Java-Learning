package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number;
		do {
			System.out.print("Introduce un número: ");
			number = sc.nextInt();
			if(number >= 0) {
				System.out.println("El cuadrado de "+number+" es " + (number*number));	
			} else {
				System.out.println("Hasta luego!");
			}
		} while (number >= 0);
		sc.close();
	}
}
