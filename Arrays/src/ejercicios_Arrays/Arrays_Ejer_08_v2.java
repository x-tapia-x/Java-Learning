package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_08_v2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);


		int numeros[] = new int[10];
		int unicos[] = new int[10];
		int frecuencias[] = new int[10];

		for (int i = 0; i < numeros.length; i++) {
			System.out.print((i + 1) + ". Ingresa un número: ");
			numeros[i] = sc.nextInt();
		}
		int cont = 0;
		boolean yaEstá;
		// hacerlo con posiciones
		for (int i = 0; i < numeros.length; i++) {
			yaEstá = false;
			for (int a = 0; a < cont; a++) {
				if (unicos[a] == numeros[i]) {
					yaEstá = true;
					break;
				}
			}
			if (!yaEstá) {
				unicos[cont] = numeros[i];
				for (int k = 0; k < numeros.length; k++) {
					if (numeros[i] == numeros[k]) {
						frecuencias[cont]++;
					}
				}
				cont++;
			}
		}

		int frecuenciaMax = 0;
		int posMaxF = -1;
		for (int j = 0; j < frecuencias.length; j++) {
			if (frecuencias[j] > frecuenciaMax) {
				frecuenciaMax = frecuencias[j];
				posMaxF = j;
			}
		}

		System.out.println("El número " + unicos[posMaxF] + " se ha repedito más veces(" + frecuenciaMax + ")");

		for (int i = 0; i < cont; i++) {
			System.out.println("Numero: " + unicos[i]);
			System.out.println("Veces: " + frecuencias[i]);
		}

		sc.close();
	}

}
