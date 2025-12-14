package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numeros[] = new int[5];
		int otrosNumeros[] = new int[5];
		int ambos[] = new int[5];
		int primero[] = new int[5];

		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Ingresa un número: ");
			numeros[i] = sc.nextInt();
			// no deberia especificar que el número no se repita en el array? es decir que
			// sean números distintos
		}
		System.out.println(" Otros: ");
		for (int i = 0; i < otrosNumeros.length; i++) {
			System.out.print((i + 1) + ". Ingresa otro número: ");
			otrosNumeros[i] = sc.nextInt();
		}

		int contAmbos = 0;
		int contPrimero = 0;
		boolean noEncontrado;
		for (int i = 0; i < numeros.length; i++) {
			noEncontrado = true;
			for (int j = 0; j < otrosNumeros.length; j++) {
				if (numeros[i] == otrosNumeros[j]) {
					ambos[contAmbos] = numeros[i];
					contAmbos++;
					noEncontrado = false;
					break;
				}
			}

			if (noEncontrado) {
				primero[contPrimero] = numeros[i];
				contPrimero++;
			}
		}
		System.out.println("Ambos");
		for (int i = 0; i < contAmbos; i++) {
			System.out.println(ambos[i]);
		}
		System.out.println("Solo en el primero");
		for (int i = 0; i < contPrimero; i++) {
			System.out.println(primero[i]);
		}
		
		sc.close();
	}

}
