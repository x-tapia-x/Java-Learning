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

			int anterior = casosPrueba[0], actual = 0, sucesion = casosPrueba[1] - casosPrueba[0];
			int cambios = 0;
			boolean pasado = false;

			for (int i = 1; i < casosPrueba.length; i++) {
				actual = casosPrueba[i];
				if (actual >= limite) {
					actual -= limite;
				}
				if (anterior >= limite) {
					anterior -= limite;
				}

				System.out.println("Actual: " + actual + " -- Anterior: " + anterior);
				if (pasado) {
					if (anterior - actual != sucesion) {
						sucesion = anterior - actual;
						cambios++;
					}
				} else {

					if (actual - anterior != sucesion) {
						sucesion = actual - anterior;
						cambios++;
					}
				}
				anterior = actual;
			}
			System.out.println("Cambios: " + cambios);
			System.out.println("Prox: " + (actual + sucesion));

		} catch (NumberFormatException e) {
			System.out.println("Error: Caso de prueba no númerico");
		}

	}

}
