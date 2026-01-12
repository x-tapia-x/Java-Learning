package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_02 {

	public static void main(String[] args) {
		/*
		 * Leed 5 números en un array, sólo dejad introducir cada número si es positivo,
		 * si no lo es volved a pedirlo hasta que lo sea. Después recorred el array y
		 * mostrad sus cuadrados.
		 */
		Scanner sc = new Scanner(System.in);
		int[] numeros = new int[5];
		int num;
		for (int i = 0; i < numeros.length; i++) {
			do {
				System.out.print((i + 1) + ". Escribe un número: ");
				num = sc.nextInt();
				if (num > 0) {
					numeros[i] = num;
				} else {
					System.out.println("No es un número positivo. Introduce otro");
				}
			} while (num <= 0);
		}
		for (int i = 0; i < numeros.length; i++) {
			System.out.println("-> " + numeros[i] + " --> " + numeros[i] * numeros[i]);
		}
	}

}
