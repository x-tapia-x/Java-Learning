package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, suma = 0;
		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				suma += i;
			}
		}
		if (suma == num) {
			System.out.println("Es perfecto");
		} else {
			System.out.println("No es perfecto");
		}

		sc.close();
	}
}