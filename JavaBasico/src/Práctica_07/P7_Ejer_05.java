package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double precioEntrada = 5, precioFinal;
		char diaSemana;
		int edad;

		do {
			System.out.print("Introduce el dia de la semana(L,M,X,J,V,S,D): ");
			diaSemana = sc.nextLine().charAt(0);
			diaSemana = Character.toUpperCase(diaSemana);
		} while (!validarDia(diaSemana));

		boolean otraEdad;
		do {
			System.out.print("Edad: ");
			edad = sc.nextInt();
			precioFinal = precio(diaSemana, edad, precioEntrada);
			System.out.println(precioFinal);
			System.out.println("Deseas anotar otra edad?(true/false) ");
			otraEdad = sc.nextBoolean();
		} while (otraEdad);
		sc.close();
	}

	public static boolean validarDia(char dia) {
		switch (dia) {
		case 'L':
		case 'M':
		case 'X':
		case 'J':
		case 'j':
		case 'V':
		case 'S':
		case 'D':
			return true;
		default:
			return false;
		}
	}

	public static double precio(char dia, int edad, double precioEntrada) {
		if (dia == 'M' && edad > 65) {
			precioEntrada -= precioEntrada * 0.5;
		} else if (dia == 'X') {
			precioEntrada -= precioEntrada * 0.2;
		} else if ((dia == 'D' || dia == 'S') && edad < 18) {
			precioEntrada -= precioEntrada * 0.15;
		}
		return precioEntrada;
	}
}
