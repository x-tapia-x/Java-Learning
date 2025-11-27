package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double importeInicial, importeFinal, descuento;
		System.out.print("Introduce el importe inicial: ");
		importeInicial = sc.nextDouble();
		
		System.out.print("Introduce el importe final: ");
		importeFinal = sc.nextDouble();
		
		descuento = importeInicial - (importeFinal*100)/importeInicial;
		System.out.println("El descuento es: "+descuento);
		sc.close(); // Cerrar Scanner
	}
}
