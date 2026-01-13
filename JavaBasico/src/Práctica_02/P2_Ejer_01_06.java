package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_06 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);

		int edad, nivelEstudios;
		double ingresos;
		boolean jasp = false;

		System.out.print("Escribe tu edad: ");
		edad = entrada.nextInt();

		System.out.print("Escribe tu nivel de estudios: ");
		nivelEstudios = entrada.nextInt();

		System.out.print("Escribe tus ingresos: ");
		ingresos = entrada.nextDouble();

		// System.out.println("Edad: " + edad);
		// System.out.println("Estudios: " + nivelEstudios);
		// System.out.println("Ingresos: " + ingresos);

		if (edad < 28 && nivelEstudios > 3 && ingresos > 28000) {
			jasp = true;
		}
		System.out.println(jasp);

		entrada.close(); // Cerrar Scanner
	}
}
