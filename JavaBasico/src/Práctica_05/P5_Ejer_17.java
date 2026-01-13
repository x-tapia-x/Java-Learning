package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_17 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int operacion, num1, num2;

		System.out.println("------ \t CALCULADORA \t ------");
		System.out.println("Sumar (1)");
		System.out.println("Restar (2)");
		System.out.println("Multiplicar (3)");
		System.out.println("Dividir (4)");
		System.out.print("¿Qué quieres hacer?: ");
		operacion = sc.nextInt();
		while (operacion > 4 || operacion < 1) {
			System.out.print("¿Qué quieres hacer(1-4)?: ");
			operacion = sc.nextInt();

		}

		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();

		System.out.print("Escribe otro número: ");
		num2 = sc.nextInt();

		if (operacion == 1) {
			System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
		} else if (operacion == 2) {
			System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
		} else if (operacion == 3) {
			System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
		} else {
			System.out.println(num1 + " : " + num2 + " = " + (num1 / num2));
		}

		sc.close();
	}
}
