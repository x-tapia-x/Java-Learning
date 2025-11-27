package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int cont = 1, mayor = 0, contAnterior;
		char letra = ' ', anterior, letraAnterior, letraMayor = ' ';

		do {
			anterior = letra;
			System.out.print("Escribe una letra: ");
			letra = sc.nextLine().charAt(0);

			if (letra == anterior) {
				cont++;
			} else {
				// System.out.println("Se ha ingresado un letra diferente -----------");
				letraAnterior = anterior;
				contAnterior = cont;
				cont = 1;

				if (letraMayor == ' ') {
					// System.out.println("Primero");
					letraMayor = letraAnterior;
					mayor = contAnterior;
					// System.out.println("Mayor: "+mayor);
					// System.out.println("Letra Mayor: "+letraMayor);
				} else {
					if (mayor < contAnterior) {
						// System.out.println("Segundo");
						mayor = contAnterior;
						letraMayor = letraAnterior;
						// System.out.println("Mayor: "+mayor);
						// System.out.println("Letra Mayor: "+letraMayor);
					}
				}
				
				

				// System.out.println("Cantidad de la letra Anterior" + "(" + letraAnterior + "): " + contAnterior);
			}

			System.out.println("Cantidad ingresados de " + letra + ": " + cont);
			System.out.println();

		} while (letra != '$');
		System.out.println("============================");
		System.out.println("La secuencia más larga es de la letra "+letraMayor+" que aparece "+mayor+" veces");

		sc.close();
	}
}
