package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int number, suma=0, contador=0;
		
		do {
			System.out.print("Introduce un número: ");
			number = sc.nextInt();
			if (number >= 0) {
				suma = suma + number;
				contador++;
				System.out.println("Suma --> "+suma);
				System.out.println("Números introducidos --> "+contador);
			} else {
				System.out.println("La media de los números introducidos es: "+suma/contador);
				System.out.println("Hasta luego!");
			}
		} while (number >= 0);
		sc.close();
	}
}
