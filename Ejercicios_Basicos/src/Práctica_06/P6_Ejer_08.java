package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año, suma, resto = 0;
		System.out.print("Ingresa tu día de nacimiento: ");
		dia = sc.nextInt();
		System.out.print("Ingresa tu mes de nacimiento: ");
		mes = sc.nextInt();
		System.out.print("Ingresa tu año de nacimiento: ");
		año = sc.nextInt();
		suma = dia + mes + año;
		System.out.println("Suma: " + suma);
		do {
			resto += suma % 10;
			suma = suma / 10;
		} while (suma > 0);
		
		suma = resto;
		System.out.println("Suma: " + suma);
		resto = 0;
		
		do {
			resto += suma % 10;
			suma = suma / 10;
		} while (suma > 0);

		System.out.println("LuckyNumber: " + resto);

		
		System.out.println();
		sc.close();
	}
}
