package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int edad, edades = 0, mayores = 0, grandes = 0, alumnos = 5;
		double estatura, estaturas = 0;

		for (int i = 1; i <= alumnos; i++) {
			System.out.print("Introduce la edad del alumno Nº" + i + ": ");
			edad = sc.nextInt();

			System.out.print("Introduce la estura(en metros) del alumno Nº" + i + ": ");
			estatura = sc.nextDouble();

			edades = edades + edad;
			estaturas = estaturas + estatura;
			if (edad > 18) {
				mayores++;
			}
			if (estatura > 1.75) {
				grandes++;
			}
		}

		System.out.println(" - Edad media: " + (double) (edades / alumnos ));
		System.out.println(" - Altura media: " + estaturas / alumnos);
		System.out.println("Mayores que 18: " + mayores);
		System.out.println("Miden más que 1.75m: " + grandes);
		sc.close();
	}
}
