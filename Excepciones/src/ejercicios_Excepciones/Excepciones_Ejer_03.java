package ejercicios_Excepciones;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Excepciones_Ejer_03 {
	
	static Scanner sc;
	public static void main(String[] args) {
		sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		int numero, suma = 0, cont = 0;
		int media;
		do {
			numero = leerInt();
			if (numero != 0) {
				suma += numero;
				cont++;
			}
		} while (numero != 0);
		media = dividir(suma, cont);
		// ArithmeticException
		System.out.println("Suma: " + suma);
		System.out.println("Media: " + media);
	}
	public static int leerInt() {
		int numero = 0;
		boolean correcto = false;
		while (!correcto) {
			try {
				System.out.print("Anota número: ");
				numero = sc.nextInt();
				correcto = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("No has anotado un número");
			}
		}
		return numero;
	}
	public static int dividir(int a, int b) {
		int div = 0;
		try {
			div = a / b;
		} catch (ArithmeticException e) {
			System.out.println("No se puede dividir por cero");
		}
		return div;
	}


}
