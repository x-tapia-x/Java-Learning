package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class P5_R_Ejer_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, aleat;
		Random r = new Random();
		aleat = r.nextInt(10);

		System.out.print("Introduce un número: ");
		number = sc.nextInt();

		while (number != aleat) {
			if (number > aleat) {
				System.out.println("Es menor!");
			} else {
				System.out.println("Es mayor ._.");
			}
			System.out.print("Introduce un número: ");
			number = sc.nextInt();
		}
		
		System.out.println("Enhorabuena!! has acertado");

		sc.close();
	}
}
