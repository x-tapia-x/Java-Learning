package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char letra;
		boolean entrar = true, salir = false;
		int numLetra, fallos = 0, intentos = 0;

		System.out.println("=== Vamos a aprender el abecedario ===");
		for (int i = 65; i <= 90; i++) {
			int j = i + 32;

			if (i == 79 && entrar) {
				i = 'ñ';
				j = 'Ñ';
				entrar = false;
				salir = true;
			}

			System.out.print("Ingresa una letra: ");
			letra = sc.nextLine().charAt(0);

			numLetra = (int) letra;
			System.out.println(numLetra);

			if (numLetra == i || numLetra == j) {
				System.out.println("Correcto");
			} else {
				System.out.println("Mal!!! la letra era: " + (char) i);
				fallos++;
			}
			if (fallos > 2) {
				System.out.println("------------------------------------");
				if (intentos > 3) {
					System.out.println("Has superado tu límite de intentos");
					i = 100;
				} else {
					System.out.println("Has superado tu limite de errores, volvemos a empezar");
					i = 64;
					fallos = 0;
					intentos++;
				}
			}
			if(salir) {
				i = 78;
				salir = false;
			}
		}
		System.out.println("--- FIN DEL JUEGO ---");
		sc.close();
	}
}
