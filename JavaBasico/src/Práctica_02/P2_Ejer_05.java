package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double base, altura, area;
		System.out.println("CALCULAR LA BASE DE UN TRIANGULO");
		System.out.print("Introduce la base: ");
		base = sc.nextDouble();
		
		System.out.print("Introduce la altura: ");
		altura = sc.nextDouble();
		
		area = (base*altura)/2;
		
		System.out.println("Tu media es: "+area);
		sc.close(); // Cerrar Scanner
	}
}
