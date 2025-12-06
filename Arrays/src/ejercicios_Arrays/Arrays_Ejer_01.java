package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numeros[] = new int[10];
		int pares = 0, impares = 0;

		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Escribre un número: ");
			numeros[i] = sc.nextInt();
		}

		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 == 0) {
				pares++;
			}
		}

		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 != 0) {
				impares++;
			}
		}

		System.out.println("Hay " + pares + " números pares");
		System.out.println("Hay " + impares + " números impares");
		sc.close();
	}
}
