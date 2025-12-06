package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int cant, num, ultimo, cont = 0;
		System.out.print("Cuantos números se van a leer?: ");
		cant = sc.nextInt();
		int numeros[] = new int[cant];

		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Escribe un número: ");
			numeros[i] = sc.nextInt();
		}
		ultimo = numeros[cant - 1];
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] == ultimo) {
				cont++;
			}
		}

		System.out.println(ultimo + " se repite " + cont + " veces");

		sc.close();
	}

}
