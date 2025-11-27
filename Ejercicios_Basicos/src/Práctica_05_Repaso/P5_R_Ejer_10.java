package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int nota, suspensos = 0, aprobados = 0, notables = 0, sobresalientes = 0;
		System.out.print("Nota: ");
		nota = sc.nextInt();

		while (nota != -1) {
			if (nota >= 0 && nota <= 10) {
				if (nota < 5) {
					suspensos++;
				} else {
					if (nota < 7) {
						aprobados++;
					} else {
						if (nota < 9) {
							notables++;
						} else {
							sobresalientes++;
						}
					}
				}
			}

			System.out.print("Nota: ");
			nota = sc.nextInt();
		}

		System.out.println("Suspensos: " + suspensos);
		System.out.println("Aprobados: " + aprobados);
		System.out.println("Notables: " + notables);
		System.out.println("Sobresalientes: " + sobresalientes);

		sc.close();
	}
}
