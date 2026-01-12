package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_01 {

	public static void main(String[] args) {
		/*
		 * Leed 10 números en un array. Una vez leídos todos recorred el array y mostrad
		 * los que son pares, recorredlo de nuevo para mostrar los impares.
		 */

		Scanner sc = new Scanner(System.in);
		int[] numeros = new int[10];
		int num;
		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Escribe un número: ");
			num = sc.nextInt();
			numeros[i] = num;
		}

		System.out.println("Pares: ");
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 == 0) {
				System.out.println(numeros[i]);
			}
		}
		System.out.println("Impares: ");
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 != 0) {
				System.out.println(numeros[i]);
			}
		}
	}

}
