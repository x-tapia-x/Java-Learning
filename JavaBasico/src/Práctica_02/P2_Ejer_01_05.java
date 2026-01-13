package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_05 {

	public static void main(String[] args) {
		Scanner entrada=new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);
		
		double radio, area;
		final double PI = 3.14;
		
		System.out.print("Escribe el radio de la circunferencia: ");
		radio = entrada.nextInt(); // solo funciona con enteros
		
		// Math.pow(base, exponente); Calcula 3^2
		area = PI * Math.pow(radio,2);
		System.out.println("El area de la circunferencia es: " + area);

        entrada.close();  // Cerrar Scanner 
	}
}

