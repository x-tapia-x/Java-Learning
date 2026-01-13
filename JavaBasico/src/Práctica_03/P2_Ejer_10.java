package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		int categoria, seccion = 0, diasTrabajados, diasBaja;
		double suplemento = 0, sueldoFinal;
		final double salarioBase = 1000;

		System.out.print("Ingresa categoria A(1), B(2) o C(3): ");
		categoria = sc.nextInt();
		while (categoria < 1 || categoria > 3) {
			System.out.print("Ingresa categoria A(1), B(2) o C(3): ");
			categoria = sc.nextInt();
		}

		System.out.println("Categoria: " + categoria);

		if (categoria == 1 || categoria == 2) {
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
				diasBaja= sc.nextInt();
				suplemento -= diasBaja * 30;
			} else {
				suplemento = 120;
			}
		}
		sueldoFinal = salarioBase + suplemento;
		System.out.println("Salario Final: " + sueldoFinal+"€");
		sc.close();
	}
}
