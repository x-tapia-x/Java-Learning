package Práctica_05;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class P5_Ejer_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		int number, numberWin;
		
		
		// Declaro clase Random
		Random r = new Random();
		numberWin = r.nextInt(10);// entre 0 y 9

		do {
			System.out.print("Introduce un número(0-9): ");
			number = sc.nextInt();
			if (number > numberWin) {
				System.out.println("Menor!");
			} else {
				if (number < numberWin) {
					System.out.println("Mayor!");	
				} else {
					System.out.println("Has acertado. Hasta luego!");
				}
			}
		} while (number != numberWin);
		sc.close();
	}
}
