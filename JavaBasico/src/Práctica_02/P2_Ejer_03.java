package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double importe, porcentaje;
		System.out.print("Escribe un importe: ");
		importe = sc.nextDouble();
		System.out.print("Escribe un porcentaje: ");
		porcentaje = sc.nextDouble();
		importe -= importe * porcentaje/100;

		System.out.println("Importe reducido: "+importe);
		sc.close(); // Cerrar Scanner
	}
}
