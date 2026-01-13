package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double precio;


		System.out.print("Escribe el precio: ");
		precio = sc.nextDouble();

		if(precio >= 6 && precio < 60) {
			precio -= precio * 0.05;
		}
		if(precio >= 60){
			precio -= precio * 0.10;
		}
		
		System.out.println("Precio: " + precio+"€");
		sc.close();
	}
}
