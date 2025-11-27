package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, factorial;
		boolean factoMas;
		do {
			System.out.print("Escribe un número: ");
			num = sc.nextInt();
			while (num < 0) {
				System.out.print("Escribe un número POSITIVO: ");
				num = sc.nextInt();
			}
			factorial = sacarFactorial(num);
			System.out.println(factorial);
			System.out.print("Quieres calcular otro factorial? (true o false): ");
			factoMas = sc.nextBoolean();
		} while (factoMas);
		System.out.println("Hasta luego!");
		sc.close();

	}

	public static int sacarFactorial(int num) {
		int facto = 1;
		for (int i = num; i > 0; i--) {
			facto *= i;
		}
		return facto;
	}
}
