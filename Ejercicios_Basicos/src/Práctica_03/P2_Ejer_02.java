package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2;
		System.out.print("Escribe un número: ");
		num1 = sc.nextInt();
		System.out.print("Escribe segundo número: ");
		num2 = sc.nextInt();
		while (num1 == num2) {
			System.out.print("Escribe otro número(distinto al primero): ");
			num2 = sc.nextInt();
		}
		if (num1 > num2) {
			System.out.println(num1 +" > "+ num2);
		} else if (num1 < num2) {
			System.out.println(num2 +" > "+ num1);
		} 
		sc.close();
	}
}
