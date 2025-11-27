package Debugger;

import java.util.Locale;
import java.util.Scanner;

public class Ejer_Debugger_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2;
		int primero, ultimo;

		do {
			System.out.print("Anota un número: ");
			num1 = sc.nextInt();
		} while (num1 < 0);
		do {
			System.out.print("Anota un número: ");
			num2 = sc.nextInt();
		} while (num2 < 0 && num1 == num2);

		if (num1 > num2) {
			primero = num2;
			ultimo = num1;
		} else {
			primero = num1;
			ultimo = num2;
		}
		System.out.println("Los numeros son:");
		System.out.println(primero);
		while (primero <= ultimo) {
			primero++;
			System.out.println(primero);
		}

		sc.close();
	}

}