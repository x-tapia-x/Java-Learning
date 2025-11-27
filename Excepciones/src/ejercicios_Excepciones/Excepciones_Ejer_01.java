package ejercicios_Excepciones;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Excepciones_Ejer_01 {

	static Scanner sc;

	public static void main(String[] args) {
		sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double numero;
		numero = leerDouble();
		System.out.println(numero);
	}

	public static double leerDouble() {
		double numero = 0;
		boolean correcto = false;
		while (!correcto) {
			try {
				System.out.print("Anota número: ");
				numero = sc.nextDouble();
				correcto = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("No has anotado un número");
			}
		}
		return numero;
	}

}
