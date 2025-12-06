package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numeros[] = new int[5];
		int num, cuadrado;
		for (int i = 0; i < numeros.length; i++) {
			do {
				System.out.print((i + 1) + ". Escribe un número: ");
				num = sc.nextInt();
				if (num > 0) {
					numeros[i] = num;
				}
			} while (num <= 0);
		}

		for (int i = 0; i < numeros.length; i++) {
			cuadrado = numeros[i] * numeros[i];
			System.out.println("Cuadrado de " + numeros[i] + ": " + cuadrado);
		}

		sc.close();
	}

}
