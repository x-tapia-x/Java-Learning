package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int ordenDia = 0;
		boolean continuar = true;

		do {

			System.out.print("Escribe el orden del dia (1-366): ");
			ordenDia = sc.nextInt();
			if (ordenDia >= 1 && ordenDia <= 366) {
				calcularDiaMes(ordenDia);
			}
			System.out.println("-----------------------------");
			System.out.print("Otra fecha? (true/false): ");
			continuar = sc.nextBoolean();
		} while (continuar);
		sc.close();
	}

	public static int calcularDiaMes(int ordenDia) {
		int dia = 0, mes = 0;

		for (int cont = 1; cont <= 12; cont++) {
			mes = cont;
			switch (cont) {
			case 4:
			case 6:
			case 9:
			case 11:
				if (ordenDia <= 30) {
					dia = ordenDia;
					letraMes(dia, mes);
					return 0;
				} else {
					ordenDia -= 30;
				}
				break;
			case 1:
			case 3:
			case 5:
			case 7:
			case 8:
			case 10:
			case 12:
				if (ordenDia <= 31) {
					dia = ordenDia;
					letraMes(dia, mes);
					return 0;
				} else {
					ordenDia -= 31;
				}
				break;
			case 2:
				if (ordenDia <= 28) {
					dia = ordenDia;
					letraMes(dia, mes);
					return 0;
				} else {
					ordenDia -= 28;
				}
				break;
			}
		}
		return 0;
	}

	public static int letraMes(int dia, int mes) {

		switch (mes) {
		case 1:
			System.out.println(dia + " de Enero");
			break;
		case 2:
			System.out.println(dia + " de Febrero");
			break;
		case 3:
			System.out.println(dia + " de Marzo");
			break;
		case 4:
			System.out.println(dia + " de Abril");
			break;
		case 5:
			System.out.println(dia + " de Mayo");
			break;
		case 6:
			System.out.println(dia + " de Junio");
			break;
		case 7:
			System.out.println(dia + " de Julio");
			break;
		case 8:
			System.out.println(dia + " de Agosto");
			break;
		case 9:
			System.out.println(dia + " de Septiembre");
			break;
		case 10:
			System.out.println(dia + " de Octubre");
			break;
		case 11:
			System.out.println(dia + " de Noviembre");
			break;
		case 12:
			System.out.println(dia + " de Diciembre");
			break;
		}
		return 0;
	}
}
