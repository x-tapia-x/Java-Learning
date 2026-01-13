package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_01B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String palabra;
		char letra, primeraLetra = 'z';
		int caracteres, cont = 0;

		System.out.print("Escribe 50 letras: ");
		// abcaaadfgaabcaaadfgaabcaaadfgaabcaaadfgaabcaaadfga
		palabra = sc.next();
		caracteres = palabra.length();

		if (caracteres == 50) {
			System.out.println("Palabra: " + palabra);
			for (int i = 1; i < 50; i++) {
				primeraLetra = palabra.charAt(0);
				letra = palabra.charAt(i);
				if (letra == primeraLetra) {
					cont++;
					System.out.println("Letra: " + letra + " (" + cont + ")");
				}
			}
			System.out.println("Hay " + cont + " repeticiones de la letra " + primeraLetra);
		} else {
			System.out.println("La palabra introducida no contiene 50 letras");
		}

		sc.close();
	}
}
