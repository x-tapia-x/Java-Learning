package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_03 {

	public static void main(String[] args) {
		/*
		 * El usuario dice cuántos números va a leer, a continuación leemos la cantidad
		 * de números indicada y los guardamos en un array. Decid cuántas veces se
		 * repite el último número.
		 */
		Scanner sc = new Scanner(System.in);
		System.out.print("Cantidad de números: ");
		int cantidad = sc.nextInt();

		int[] numeros = new int[cantidad];
		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Número: ");
			numeros[i] = sc.nextInt();
		}

		int ultimo = numeros[cantidad - 1];
		int cont = 0;
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] == ultimo) {
				cont++;
			}
		}
		System.out.println(ultimo + " se retipe " + cont + " veces");
	}

}
