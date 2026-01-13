package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int contadorActual, contadorAnterior, consumo;
		final int gastosFijos = 2;
		double precioFinal;

		System.out.print("Introduce la lectura el contador Actual: ");
		contadorActual = sc.nextInt();

		System.out.print("Introduce la lectura el contador Anterior: ");
		contadorAnterior = sc.nextInt();

		consumo = contadorActual - contadorAnterior;
		System.out.println("Consumo: " + consumo);

		precioFinal = 0;

		if (consumo <= 100) {
			precioFinal = consumo * 0.5;
			System.out.println("Precio (<100) --> " + precioFinal);
		} else {
			precioFinal = 100 * 0.5;
			if (consumo <= 250) {
				precioFinal += (consumo - 100) * 0.7;
			} else {
				precioFinal += 150 * 0.7;
				precioFinal += (consumo - 250) * 1;
			}
		}

		precioFinal += gastosFijos;
		System.out.println("Importe a pagar: " + precioFinal);
		sc.close();
	}
}
