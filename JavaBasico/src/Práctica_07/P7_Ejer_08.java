package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año, luckyNumber;
		boolean mas;

		do {
			System.out.print("Día de nacimiento: ");
			dia = sc.nextInt();
			System.out.print("Mes de nacimiento: ");
			mes = sc.nextInt();
			System.out.print("Año de nacimiento: ");
			año = sc.nextInt();
			if (validarFecha(dia, mes, año)) {
				luckyNumber = luckyNumber(dia, mes, año);
				System.out.println("Lucky Number: " + luckyNumber);
				System.out.println("------------------");

			}

			System.out.print("Otra Fecha (true/false)?: ");
			mas = sc.nextBoolean();
		} while (mas);
		sc.close();
	}

	public static boolean validarFecha(int dia, int mes, int año) {
		switch (mes) {
		case 4:
		case 6:
		case 9:
		case 11:
			if (dia < 1 || dia > 30) {
				System.out.println("Error en el dia");
				return false;
			}
			break;
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			if (dia < 1 || dia > 31) {
				System.out.println("Error en el dia");
				return false;
			}
			break;
		case 2:
			if (esBisiesto(año)) {
				if (dia < 1 || dia > 29) {
					System.out.println("Error en el dia");
					return false;
				}
			} else {
				if (dia < 1 || dia > 28) {
					System.out.println("Error en el dia");
					return false;
				}
			}
			break;
		default:
			System.out.println("Mes incorrecto");
			return false;
		}
		return true;
	}

	public static int luckyNumber(int dia, int mes, int año) {
		int suma, resto = 0;
		suma = dia + mes + año;
		System.out.println("Suma: " + suma);
		do {
			resto += suma % 10;
			suma = suma / 10;
		} while (suma > 0);

		suma = resto;
		System.out.println("Suma: " + suma);
		resto = 0;

		do {
			resto += suma % 10;
			suma = suma / 10;
		} while (suma > 0);

		return resto;
	}

	public static boolean esBisiesto(int año) {
		if (año % 4 == 0) {
			if (año % 100 == 0 && año % 400 != 0) {
				return false;
			}
		} else {
			return false;
		}
		return true;
	}
}
