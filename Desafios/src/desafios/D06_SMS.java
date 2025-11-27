package desafios;

import java.util.Locale;
import java.util.Scanner;

public class D06_SMS {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		boolean continuar;
		String pulsaciones, salida;
		char caracter, primero, otro;
		int tamaño, contIguales, posicion;

		do {
			salida = "";
			otro = ' ';
			posicion = 0;
			contIguales = 1;
			System.out.print("Pulsaciones: ");
			pulsaciones = sc.nextLine();

			do {
				tamaño = pulsaciones.length();
				primero = pulsaciones.charAt(posicion);
				if (primero != ' ') {
					posicion++;
					do {
						if (posicion >= tamaño) {
							break;
						}
						otro = pulsaciones.charAt(posicion);

						if (otro == ' ') {
							break;
						}

						if (primero == otro) {
							contIguales++;
							// System.out.println("--> " + otro);
							posicion++;
						}
						// System.out.println("Pos: " + posicion);
					} while (primero == otro && posicion < tamaño);
					/*
					 * System.out.println("Fin caracter: " + primero + " en la pos: " + posicion);
					 * System.out.println("Caracter: " + primero); System.out.println("Iguales: " +
					 * contIguales);
					 */
					caracter = caracteres(primero, contIguales);
					// System.out.println("Patron: " + caracter);
					salida = salida + caracter;

					contIguales = 1;
					// System.out.println("-------------");
					// segpos++;
					// otros = pulsaciones.charAt(posicion + segpos);
				} else {
					posicion++;
				}
			} while (posicion < tamaño);

			// System.out.println("===============");
			System.out.println(salida);
			System.out.print("Quieres continuar?: ");
			continuar = sc.nextBoolean();
			System.out.println();
			sc.nextLine();
		} while (continuar);

		sc.close();
	}

	public static char caracteres(char num, int veces) {
		switch (num) {
		case '0':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return '-';
			else if (veces == 2)
				return '_';
			else if (veces == 3)
				return ':';
			else if (veces == 4)
				return '0';
			break;
		case '1':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return '.';
			else if (veces == 2)
				return ';';
			else if (veces == 3)
				return ' ';
			else if (veces == 4)
				return '1';
			break;
		case '2':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 'a';
			else if (veces == 2)
				return 'b';
			else if (veces == 3)
				return 'c';
			else if (veces == 4)
				return '2';
			break;
		case '3':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 'd';
			else if (veces == 2)
				return 'e';
			else if (veces == 3)
				return 'f';
			else if (veces == 4)
				return '3';
			break;
		case '4':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 'g';
			else if (veces == 2)
				return 'h';
			else if (veces == 3)
				return 'i';
			else if (veces == 4)
				return '4';
			break;
		case '5':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 'j';
			else if (veces == 2)
				return 'k';
			else if (veces == 3)
				return 'l';
			else if (veces == 4)
				return '5';
			break;
		case '6':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 'm';
			else if (veces == 2)
				return 'n';
			else if (veces == 3)
				return 'o';
			else if (veces == 4)
				return '6';
			break;
		case '7':
			veces = ciclarVeces(veces, 5);
			if (veces == 1)
				return 'p';
			else if (veces == 2)
				return 'q';
			else if (veces == 3)
				return 'r';
			else if (veces == 4)
				return 's';
			else if (veces == 5)
				return '7';
			break;
		case '8':
			veces = ciclarVeces(veces, 4);
			if (veces == 1)
				return 't';
			else if (veces == 2)
				return 'u';
			else if (veces == 3)
				return 'v';
			else if (veces == 4)
				return '8';
			break;
		case '9':
			veces = ciclarVeces(veces, 5);
			if (veces == 1)
				return 'x';
			else if (veces == 2)
				return 'w';
			else if (veces == 3)
				return 'y';
			else if (veces == 4)
				return 'z';
			else if (veces == 5)
				return '9';
			break;

		}
		return ' ';
	}

	public static int ciclarVeces(int veces, int maxVeces) {
		if (maxVeces == 4)
			if (veces > 4)
				veces -= 4;
			else if (maxVeces == 5)
				if (veces > 4)
					veces -= 5;
		return veces;
	}
}
