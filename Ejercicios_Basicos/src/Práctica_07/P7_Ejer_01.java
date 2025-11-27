package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numEmple, horasExtra;
		float sueldo, precioHora, otrosIngresos, percibe;

		do {
			System.out.print("Número de empleado: ");
			numEmple = sc.nextInt();

			if (numEmple == 0) {
				break;
			}

			System.out.print("Sueldo: ");
			sueldo = sc.nextFloat();

			System.out.print("Horas Extra: ");
			horasExtra = sc.nextInt();

			System.out.print("Precio por horas extra: ");
			precioHora = sc.nextFloat();

			System.out.print("Otros: ");
			otrosIngresos = sc.nextInt();

			percibe = flota(sueldo, horasExtra, precioHora, otrosIngresos);
			System.out.println("El empleado Nº" + numEmple + " gana " + sueldo + "€ y percibe " + percibe + "€");
			System.out.println();
		} while (numEmple > 0);
		sc.close();
	}

	public static float flota(float sueldo, int horas, float precioHora, float otros) {
		return sueldo + (horas * precioHora) + otros;
	}
}
