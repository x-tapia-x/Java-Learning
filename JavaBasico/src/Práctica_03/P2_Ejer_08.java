package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_08 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		boolean esPar;
		System.out.print("Introduce un número: ");
		num = sc.nextInt();

		esPar = num % 2 == 0;

		if (esPar) {
			System.out.println("Es par");
		} else {
			System.out.println("Es impar");
		}
		sc.close();
	}
}
