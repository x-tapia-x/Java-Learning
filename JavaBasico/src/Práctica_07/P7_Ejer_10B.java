package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_10B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		if (armstrong(num)) {
			System.out.println("Es armstrong");
		} else {
			System.out.println("No es armstrong");
		}

		sc.close();
	}

	public static boolean armstrong(int num) {
		int division = num, suma = 0, potencia, resto, digitos;
		digitos = contarDigitos(num);
		while (division > 0) {
			potencia = 1;
			resto = division % 10;
			division /= 10;
			for (int i = 1; i <= digitos; i++) {
				potencia *= resto;
				// System.out.println("Potencia: "+potencia);
			}
			suma += potencia;
			// System.out.println("Resto: " + resto);
		}
		// System.out.println("Suma: " + suma);
		if (suma == num) {
			return true;
		} else {
			return false;
		}
	}

	public static int contarDigitos(int num) {
		int division = num, cont = 0;
		while (division > 0) {
			division /= 10;
			cont++;
		}
		return cont;
	}
}
