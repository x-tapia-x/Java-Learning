package viajeEnElTiempo;

import java.util.Locale;
import java.util.Scanner;

public class prueba {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		System.out.print("Casos de prueba: ");
		String[] casos = sc.nextLine().split(" ");
		int[] casosPrueba = new int[casos.length];
		final int Limite = 1000000;
		try {
			for (int i = 0; i < casosPrueba.length; i++) {
				casosPrueba[i] = Integer.parseInt(casos[i]);
			}

			if (casosPrueba.length < 2) {
				System.out.println("No pueden ser menos de 3");
				System.exit(0);
			}

			int anterior = casosPrueba[0], actual = 0, entre, sucesion = casosPrueba[1] - casosPrueba[0];
			int cambios = 0, prox;

			for (int i = 1; i < casosPrueba.length; i++) {
				actual = casosPrueba[i];

				if ((actual - anterior) * -1 >= Limite / 2) {
					entre = ((Limite - actual) - (Limite - anterior)) - Limite;
				} else {
					entre = (Limite - actual) - (Limite - anterior);
				}

				System.out.println("Entre: " + entre);
				entre = entre * -1;
				if (entre != sucesion) {
					sucesion = entre;
					cambios++;
				}
				System.out.println("Actual: " + actual + " -- Anterior: " + anterior);
				System.out.println("Sucession: " + sucesion);
				anterior = actual;
			}
			prox = actual + sucesion;
			if (prox >= Limite) {
				prox -= Limite;
			}
			System.out.println("Cambios: " + cambios);
			System.out.println("Prox: " + prox);
		} catch (

		NumberFormatException e) {
			System.out.println("Error: Caso de prueba no númerico");
		}
	}

}
