package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_08 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] numeros = new int[10];

		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Escribe un número: ");
			numeros[i] = sc.nextInt();
		}

		int contRepite, contMayorRepe = 0, posMayor = -1;
		for (int i = 0; i < numeros.length; i++) {
			contRepite = 0;
			for (int j = 0; j < numeros.length; j++) {
				if (numeros[i] == numeros[j]) {
					contRepite++;
				}
			}
			if (contRepite > contMayorRepe) {
				contMayorRepe = contRepite;
				posMayor = i;
			}
		}

		System.out.println("El número " + numeros[posMayor] + " se repite más veces " + contMayorRepe);
	}

}
