package Práctica_01;

public class P1_Ejer_05 {
	/*
	 * Programa que calcula el área de una circunferencia de radio 5,2 centímetros
	 * (π r2 )
	 */

	public static void main(String[] args) {
		double radio, area;
		final double PI = 3.14;
		radio = 5.2;
		
		// Math.pow(base, exponente); Calcula 3^2
		area = PI * Math.pow(radio,2);
		System.out.println("El area de la circunferencia es: " + area);
	}
}
