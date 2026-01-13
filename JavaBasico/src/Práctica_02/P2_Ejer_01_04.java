package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_04 {

	public static void main(String[] args) {
		Scanner entrada=new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);
		
		double radio, longitud;
		final double PI = 3.14;
		
		System.out.print("Escribe el radio de la circunferencia: ");
		radio = entrada.nextInt(); // solo funciona con enteros
		longitud = 2 * PI * radio;
		System.out.println("La longitud de la circunferencia es: " + longitud);

        entrada.close();  // Cerrar Scanner 
	}
}

