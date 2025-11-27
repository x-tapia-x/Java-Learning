package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int sala, entradas, totalEntradas = 0, entradasMayor = 0, salaMayor = 0, contMasDiez = 0;
		do {
			System.out.println("Persona --- ");

			do {
				System.out.print("Nº de Sala: ");
				sala = sc.nextInt();
			} while (sala != 0 && sala != 1 && sala != 2);
			if (sala == 0) {
				break;
			}

			System.out.print("Entradas: ");
			entradas = sc.nextInt();

			if (entradas > entradasMayor) {
				salaMayor = sala;
				entradasMayor = entradas;
			}

			if (entradas > 10) {
				contMasDiez++;
			}
			totalEntradas += entradas;
		} while (sala != 0);
		System.out.println("===========================");
		System.out.println("Total de entradas vendidas: " + totalEntradas);
		System.out.println(
				"De la sala " + salaMayor + " se han vendido más entradas(" + entradasMayor + ") a una persona");
		if (contMasDiez > 0) {
			System.out.println("Ha habido " + contMasDiez + " personas que han vendido más de 10 entradas");
		}
		sc.close();
	}
}
