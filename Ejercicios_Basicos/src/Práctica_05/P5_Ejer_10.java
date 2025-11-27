package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int nota, cont = 1, suspensos = 0, aprobados = 0, notables = 0, sobresalientes = 0;

		do {
			do {
				System.out.print("Dime la nota " + cont + ": ");
				nota = sc.nextInt();
			} while (nota < -1 || nota > 10);
			if (nota != -1) {
				cont++;
				if (nota < 5) {
					suspensos++;
				} else if (nota < 7) {
					aprobados++;
				} else if (nota < 9) {
					notables++;
				} else {
					sobresalientes++;
				}
			}
		} while (nota != -1);

		System.out.println("Suspensos: " + suspensos);
		System.out.println("Aprobados: " + aprobados);
		System.out.println("Notables: " + notables);
		System.out.println("Sobresalientes: " + sobresalientes);
		sc.close();
	}
}
