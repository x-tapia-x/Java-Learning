package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_09_Profe {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año, suma, primero, segundo, tercero, cuarto;
		System.out.print("Ingresa tu día de nacimiento: ");
		dia = sc.nextInt();
		System.out.print("Ingresa tu mes de nacimiento: ");
		mes = sc.nextInt();
		System.out.print("Ingresa tu año de nacimiento: ");
		año = sc.nextInt();
		suma = dia + mes + año;
		System.out.println("Suma: " + suma);

		primero = suma / 1000;
		segundo = (suma / 100) % 10;
		tercero = (suma / 10) % 10;
		cuarto = (suma % 1000) % 10;
		
		/*
		System.out.println("Primero: " + primero);
		System.out.println("Segundo: " + segundo);
		System.out.println("Tercero: " + tercero);
		System.out.println("Cuarto: " + cuarto);
		*/
		suma = primero + segundo + tercero + cuarto;
		
		primero = suma / 10;
		segundo = suma % 10;
		
		suma = primero + segundo;
		
		System.out.println("LuckyNumber: " + suma);
		
		System.out.println();
		sc.close();
	}
}
