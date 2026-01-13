package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2, num3, mayor = 0;
		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();
		System.out.print("Escribe segundo número: ");
		num2 = sc.nextInt();
		while (num1 == num2) {
			System.out.print("Escribe un segundo número(distinto al primero): ");
			num2 = sc.nextInt();
		}
		System.out.print("Escribe tercer número: ");
		num3 = sc.nextInt();
		while (num1 == num3 || num2 == num3) {
			System.out.print("Escribe un tercer número(distinto al primero): ");
			num2 = sc.nextInt();
		}
		if(num1 > num2 && num1 > num3) {
			mayor = num1;
		} else {
			if(num2 > num3) {
				mayor = num2;
			} else {
				mayor = num3;
			}
		}
		/*
		if (num1 > num2 && num1 > num3) {
			mayor = num1;
		}
		if (num2 > num1 && num2 > num3) {
			mayor = num2;
		}
		if (num3 > num2 && num3 > num2) {
			mayor = num3;
		}*/
		System.out.println("Mayor: " + mayor);
		sc.close();
	}
}
