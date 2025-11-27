package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año, ordenDia = 0;
		boolean continuar = true;

		do {

			System.out.print("Escribe el dia: ");
			dia = sc.nextInt();
			System.out.print("Escribe el mes: ");
			mes = sc.nextInt();
			System.out.print("Escribe el año: ");
			año = sc.nextInt();
			if (validarFecha(dia, mes, año)) {
				ordenDia = calcularOrdenDia(dia, mes, año);
			}
			System.out.println(ordenDia);
			
			System.out.println("Otra fecha? (true/false): ");
			continuar = sc.nextBoolean();
		} while (continuar);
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

	public static int calcularOrdenDia(int dia, int mes, int año) {
		int orden = 0;
		for (int cont = 1; cont < mes; cont++) {
			switch (cont) {
			case 4:
			case 6:
			case 9:
			case 11:
				orden += 30;
				break;
			case 1:
			case 3:
			case 5:
			case 7:
			case 8:
			case 10:
			case 12:
				orden += 31;
				break;
			case 2:
				if (esBisiesto(año)) {
					orden += 29;
				} else {
					orden += 28;
				}
			}
		}
		orden += dia;
		return orden;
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
