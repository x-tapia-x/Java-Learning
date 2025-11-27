package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_02 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);

		int num1, num2, suma, resta, multiplicacion, resto;
		double division;

		System.out.print("Escribe un número: ");
		num1 = entrada.nextInt();

		System.out.print("Escribe otro número: ");
		num2 = entrada.nextInt();

		System.out.println("Numero 1: " + num1);
		System.out.println("Numero 2: " + num2);

		suma = num1 + num2;
		resta = num1 - num2;
		multiplicacion = num1 * num2;
		division = num1 / num2;
		resto = num1 % num2;

		System.out.println("La suma es: " + suma);
		System.out.println("La resta es: " + resta);
		System.out.println("La multiplicación es: " + multiplicacion);
		System.out.println("La division es: " + division);
		System.out.println("El modulo es es: " + resto);

		entrada.close(); // Cerrar Scanner
	}
}
