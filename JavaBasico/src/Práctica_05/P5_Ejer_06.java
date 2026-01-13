package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, suma=0;
		
		System.out.print("Introduce un número: ");
		number = sc.nextInt();
		while (number != 0) {
			if (number != 0) {
				suma = suma + number;
				System.out.println("Suma --> "+suma);

				System.out.print("Introduce un número: ");
				number = sc.nextInt();
			} else {
				System.out.println("La suma total de los números introducidos es: "+suma);
				System.out.println("Hasta luego!");
			}
		}
		sc.close();
	}
}
