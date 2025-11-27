package Práctica_01;

public class P1_Ejer_04 {
	/*
	 * Programa que calcula la longitud de una circunferencia de radio 3 metros
	 * (2πr)
	 */

	public static void main(String[] args) {
		double radio, longitud;
		final double PI = 3.14;
		radio = 3;
		longitud = 2 * PI * radio;
		System.out.println("La longitud de la circunferencia es: " + longitud);
	}
}
