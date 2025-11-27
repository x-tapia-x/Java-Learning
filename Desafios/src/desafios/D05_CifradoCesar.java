package desafios;

import java.util.Locale;
import java.util.Scanner;

public class D05_CifradoCesar {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char letra;

		for (int i = 1; i <= 27; i++) {
			System.out.print("Escribre una letra: ");
			letra = sc.nextLine().charAt(0);
			System.out.println(cifradoCesar(letra));
		}
		sc.close();
	}

	public static char cifradoCesar(char letra) {
		char letra3 = ' ';
		int numLetra3;
		numLetra3 = (letra + 3);
		if (Character.isUpperCase(letra)) {
			letra3 = letra3(65, 90, numLetra3);
		} else {
			letra3 = letra3(97, 122, numLetra3);
		}
		return letra3;
	}

	public static char letra3(int min, int max, int numLetra3) {
		char letra3 = ' ';
		if (numLetra3 >= min && numLetra3 <= max) {
			letra3 = (char) numLetra3;
		} else {
			if (numLetra3 > max && numLetra3 <= (max + 3)) {
				numLetra3 -= 26;
				letra3 = (char) numLetra3;
			} else {
				numLetra3 -= 3;
				letra3 = (char) numLetra3;
			}
		}
		return letra3;
	}
}
