package viajeEnElTiempo;

import java.util.Locale;
import java.util.Scanner;

public class viajeEnElTiempo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		System.out.print("Casos de prueba: ");
		String[] casos = sc.nextLine().split(" ");
		int[] casosPrueba = new int[casos.length];
		int limite = 1000000;
		try {
			for (int i = 0; i < casosPrueba.length; i++) {
				casosPrueba[i] = Integer.parseInt(casos[i]);
			}

			if (casosPrueba.length < 2) {
				System.out.println("No pueden ser menos de 3");
				System.exit(0);
			}

			int anterior = casosPrueba[0], actual = 0, entre, sucesion = casosPrueba[1] - casosPrueba[0];
			int cambios = 0, suma;
			boolean pasado = false;

			for (int i = 1; i < casosPrueba.length; i++) {
				actual = casosPrueba[i];

				entre = contar(actual, anterior);
				suma = anterior + sucesion;
				if (suma >= 1000000) {
					suma -= 1000000;
					System.out.println("ajam " + suma);
					if (suma == actual) {
						System.out.println("ok " + suma);
						entre = sucesion;
					}
				}

				System.out.println("Actual: " + actual + " -- Anterior: " + anterior);
				System.out.println("Entre: " + entre);
				anterior = actual;
			}
			System.out.println("Cambios: " + cambios);
			System.out.println("Prox: " + (actual + sucesion));

		} catch (NumberFormatException e) {
			System.out.println("Error: Caso de prueba no númerico");
		}

	}

	private static int contar(int primero, int segundo) {
		int mayor, menor, cont = 0;
		if (primero < segundo) {
			mayor = segundo;
			menor = primero;
		} else if (primero > segundo) {
			mayor = primero;
			menor = segundo;
		} else {
			return 0;
		}
		return mayor - menor;
	}
}
