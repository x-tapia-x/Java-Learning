package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		int frecuencias[] = new int[10];

		boolean continuar = true;

		do {
			do {
				System.out.print("Introduce un número: ");
				num = sc.nextInt();
			} while (num < 0 || num > 9);
			frecuencias[num]++;
			System.out.println("Deseas continuar? ");
			continuar = sc.nextBoolean();
		} while (continuar);

		for (int i = 0; i < frecuencias.length; i++) {
			System.out.println("cantidad de " + i + ": " + frecuencias[i]);
		}
		
		sc.close();
	}

}
