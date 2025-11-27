package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2, resultado;
		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();

		System.out.print("Escribe otro número: ");
		num2 = sc.nextInt();

		// FALTA HACER LA COMPROBACIÓN DE SI SE HA INTRODUCIDO UN NÚMERO
		if (num1 == 0) {
			System.out.println("Primer número nulo");

		} else {
			if (num2 == 0) {
				System.out.println("Segundo número nulo");
			} else {
				if (num1 > 0 && num2 > 0) {
					resultado = num1 + num2;
					System.out.println("Resultado Suma: " + resultado);
				} else if (num1 < 0 && num2 < 0) {
					resultado = num1 - num2;
					System.out.println("Resultado Resta: " + resultado);
				} else {
					System.out.println("No sumo ni resto números diferentes en signo");					
				}
			}
		
		}
		sc.close();
	}
}
