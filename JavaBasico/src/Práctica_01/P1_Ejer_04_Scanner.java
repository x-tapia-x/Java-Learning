package Práctica_01;

//import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class P1_Ejer_04_Scanner {
	/*
	 * Programa que calcula la longitud de una circunferencia de radio 3 metros
	 * (2πr)
	 */

	public static void main(String[] args) {
		double radio, longitud;
		final double PI = 3.1416;

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		System.out.print("Introduce el radio: (usa punto para los decimales)");
		radio = sc.nextDouble();

		longitud = 2 * PI * radio;
		System.out.println("La longitud de la circunferencia es: " + longitud + " metros");
		sc.close();
	}
}
