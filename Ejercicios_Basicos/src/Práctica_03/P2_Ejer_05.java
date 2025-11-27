package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int distancia, dias;
		double precio;
		System.out.print("Escribe la distancia(km): ");
		distancia = sc.nextInt();

		System.out.print("Escribe el número de días: ");
		dias = sc.nextInt();
		precio = distancia*0.05;
		if(distancia > 1000 && dias > 7) {
			precio-=precio*0.3;
		}
		
		System.out.println("Precio: "+precio+"€");
		sc.close();
	}
}
