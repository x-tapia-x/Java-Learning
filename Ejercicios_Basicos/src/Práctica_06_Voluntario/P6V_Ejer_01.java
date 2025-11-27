package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, resto, division, newNum = 0;

		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		division = num;

		while (division != 0) {
			newNum *= 10;

			resto = division % 10;
			division = division / 10;
			/*
			 * System.out.println("Resto: " + resto); System.out.println("Divion: " +
			 * division);
			 */
			newNum += resto;
			// System.out.println("Número invertido: "+newNum);
		}
		System.out.println("Número invertido: " + newNum);
		sc.close();
	}
}
