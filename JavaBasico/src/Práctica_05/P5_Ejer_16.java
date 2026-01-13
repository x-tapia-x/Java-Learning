package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_16 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int litros, codArticulo, litrosArtUno = 0, contFacturas = 0;
		double precio, precioTotal = 0;

		for (int i = 1; i <= 5; i++) {

			System.out.println("---- \tFactura Nº " + i + "\t ----");
			System.out.print("Código del articulo: ");
			codArticulo = sc.nextInt();
			System.out.print("Litros: ");
			litros = sc.nextInt();
			System.out.print("Precio: ");
			precio = sc.nextDouble();

			precioTotal += precio;
			
			
			
			if (codArticulo == 1) {
				litrosArtUno = litros;
			}
			if (precio > 600) {
				contFacturas++;
			}
		}
		System.out.println("---------------------------------");
		System.out.println(" Facturación Total: " + precioTotal);
		System.out.println(" Litros vendido del Articulo 1: " + litrosArtUno);
		System.out.println(" Cantidad de Facturas(>600€): " + contFacturas);
		sc.close();
	}
}
