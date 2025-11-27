package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_10B {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int seccion = 0, diasTrabajados, diasBaja;
		char categoria = ' ';
		double suplemento = 0, sueldoFinal;
		final double salarioBase = 1000;

		while (categoria != 'A' && categoria != 'B' && categoria != 'C') {
			System.out.print("Ingresa categoria (A/B/C): ");
			categoria = sc.nextLine().charAt(0);
		}

		System.out.println("Categoria: " + categoria);

		if (categoria == 'A' || categoria == 'B') {
			suplemento = 240;
		} else {
			System.out.print("Ingresa la sección: ");
			seccion = sc.nextInt();
			if (seccion == 1) {
				suplemento = 0.5;
				System.out.print("Ingresa los dias trabajados: ");
				diasTrabajados = sc.nextInt();
				suplemento *= diasTrabajados;

				System.out.print("Ingresa los dias de baja injustificada: ");
				diasBaja = sc.nextInt();
				suplemento -= diasBaja * 30;
			} else {
				suplemento = 120;
			}
		}
		sueldoFinal = salarioBase + suplemento;
		System.out.println("Salario Final: " + sueldoFinal + "€");
		sc.close();
	}
}
