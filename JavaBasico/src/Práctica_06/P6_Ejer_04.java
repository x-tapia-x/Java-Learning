package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int adultos, niños, cont = 0, entradas, grupo = 0, entradasMayor = 0;
		double precioAdulto, precioNiño, sumaTotal = 0, sumaGrupo;
		char reducida;

		System.out.println("======== ENTRADAS MUSEO ========");
		do {
			cont++;
			System.out.println("--------   Grupo Nº " + cont + "   --------");
			System.out.print("Adultos: ");
			adultos = sc.nextInt();
			System.out.print("Niños: ");
			niños = sc.nextInt();
			do {
				System.out.print("Es recucida(s/n)?: ");
				reducida = sc.next().charAt(0);
			} while (reducida != 's' && reducida != 'n');

			if (reducida == 's') {
				precioAdulto = 2;
				precioNiño = 1.2;
			} else {
				precioAdulto = 3;
				precioNiño = 2;
			}
			entradas = adultos + niños;
			sumaGrupo = precioAdulto * adultos + precioNiño * niños;
			System.out.println("Importe Total: " + sumaGrupo);
			sumaTotal += sumaGrupo;

			if (entradas > entradasMayor) {
				entradasMayor = entradas;
				grupo = cont;
			}
			sc.close();

		} while (sumaTotal <= 100);
		System.out.println("____________________");
		System.out.println("Recaudación: " + sumaTotal);
		System.out.println("El grupo Nº " + grupo + " ha sido el que más entradas a comprado: " + entradasMayor);

		System.out.println("-----");
	}
}
