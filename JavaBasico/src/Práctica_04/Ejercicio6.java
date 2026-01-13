package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año;
		boolean bisiesto = true;

		System.out.print("Ingresa un día: ");
		dia = sc.nextInt();
		System.out.print("Ingresa un mes: ");
		mes = sc.nextInt();
		System.out.print("Ingresa un año: ");
		año = sc.nextInt();

		switch (mes) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			if (dia < 1 || dia > 31) {
				System.out.println("Día incorrecto");
			}
			break;
		case 6:
		case 9:
		case 11:
			if (dia < 1 || dia > 30) {
				System.out.println("Día incorrecto");
			}
			break;
		case 2: // si es bisiesto, si no
			if (año % 4 == 0) {
				if (año % 100 == 0 && año % 400 != 0) {
					bisiesto = false;
					// } else {
					// System.out.println("Lo es");
				}
			} else {
				bisiesto = false;
			}
			if (bisiesto) {
				if (dia < 1 || dia > 29) {
					System.out.println("Día incorrecto");
				}
			} else {
				if (dia < 1 || dia > 28) {
					System.out.println("Día incorrecto");
				}
			}
			break;
		default:
			System.out.println("Mes incorrecto");
		}

		sc.close();
	}
}
