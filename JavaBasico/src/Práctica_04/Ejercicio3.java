package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2, num3, orden;

		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();

		System.out.print("Escribe un segundo número: ");
		num2 = sc.nextInt();

		System.out.print("Escribe un tercer número: ");
		num3 = sc.nextInt();

		do {
			System.out.print("¿Quieres ordenarlos de forma Ascendente(1) o Descendente(2)?: ");
			orden = sc.nextInt();
		} while (orden != 1 && orden != 2);

		if (orden == 1) {
			System.out.println("Se ordenará de forma ascendente");
			if (num1 < num2) {
				if (num1 < num3) {
					if (num2 < num3) {
						System.out.println(num1 + " < " + num2 + " < " + num3);
					} else {
						System.out.println(num1 + " < " + num3 + " < " + num2);
					}
				} else {
					System.out.println(num3 + " < " + num1 + " < " + num2);
				}
			} else {
				if (num2 < num3) {
					if (num1 < num3) {
						System.out.println(num2 + " < " + num1 + " < " + num3);
					} else {
						System.out.println(num2 + " < " + num3 + " < " + num1);
					}
				} else {
					System.out.println(num3 + " < " + num2 + " < " + num1);
				}
			}
		} else {
			System.out.println("Se ordenará de forma Descendente");
			if (num1 > num2) {
				if (num1 > num3) {
					if (num2 > num3) {
						System.out.println(num1 + " > " + num2 + " > " + num3);
					} else {
						System.out.println(num1 + " > " + num3 + " > " + num2);
					}
				} else {
					System.out.println(num3 + " > " + num1 + " > " + num2);
				}
			} else {
				if (num2 > num3) {
					if (num1 > num3) {
						System.out.println(num2 + " > " + num1 + " > " + num3);
					} else {
						System.out.println(num2 + " > " + num3 + " > " + num1);
					}
				} else {
					System.out.println(num3 + " > " + num2 + " > " + num1);
				}
			}
		}

		sc.close();
	}
}
