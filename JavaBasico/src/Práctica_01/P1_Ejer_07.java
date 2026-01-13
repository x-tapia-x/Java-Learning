package Práctica_01;

public class P1_Ejer_07 {
	/*
	 * Programa que dadas dos variables a y b, intercambie sus valores
	 */

	public static void main(String[] args) {
		int a, b, c;
		a = 10;
		b = 20;
		System.out.println("Antes:");
		System.out.println("A --> " + a);
		System.out.println("B --> " + b + "\n");
		c = a;
		a = b;
		b = c;

		System.out.println("Después:");
		System.out.println("A --> " + a);
		System.out.println("B --> " + b);
	}
}
