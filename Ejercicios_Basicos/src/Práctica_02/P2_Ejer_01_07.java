package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_07 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);

		int a, b, c;
		
		System.out.print("Escribe tu primer número: ");
		a = entrada.nextInt();
		
		System.out.print("Escribe otro número: ");
		b = entrada.nextInt();
		
		System.out.println("Antes:");
		System.out.println("A --> " + a);
		System.out.println("B --> " + b + "\n");
		c = a;
		a = b;
		b = c;

		System.out.println("Después:");
		System.out.println("A --> " + a);
		System.out.println("B --> " + b);

		entrada.close(); // Cerrar Scanner
	}
}
