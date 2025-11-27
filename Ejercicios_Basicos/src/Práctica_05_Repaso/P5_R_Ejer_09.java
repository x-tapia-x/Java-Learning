package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int edad, sumaEdad = 0, contMayores = 0;
		double estatura, sumaEstatura = 0, contEstatura = 0;
		final int Alumnos = 5;

		for (int i = 1; i <= Alumnos; i++) {
			System.out.println("Alumno Nº " + i);
			System.out.print("Edad: ");
			edad = sc.nextInt();
			System.out.print("Estatura: ");
			estatura = sc.nextDouble();
			System.out.println();
			sumaEdad += edad;
			sumaEstatura += estatura;
			if (edad > 18) {
				contMayores++;
			}
			if (estatura > 1.75) {
				contEstatura++;
			}
		}

		System.out.println("Edad media: " + sumaEdad / Alumnos);
		System.out.println("Estatura media: " + sumaEstatura / Alumnos);
		System.out.println("Mayores de 18: " + contMayores);
		System.out.println("Miden más de 1.75m: " + contEstatura);
		sc.close();
	}
}
