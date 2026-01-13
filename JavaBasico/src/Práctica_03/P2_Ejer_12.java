package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double nota;
		int notaR;

		System.out.print("Escribe una nota: ");
		nota = sc.nextDouble();
		notaR=(int)nota;
		
		// System.out.println(notaR);
		if (notaR < 5) {
			System.out.println(notaR + " .............. INSUFICIENTE");
		} else if (notaR < 6) {
			System.out.println(notaR + " .............. SUFICIENTE");
		} else if (notaR < 7) {
			System.out.println(notaR + " .............. BIEN");
		} else if (notaR <= 8) {
			System.out.println(notaR + " .............. NOTABLE");
		} else if (notaR <= 10) {
			System.out.println(notaR + " .............. SOBRESALIENTE");
		}

		sc.close();
	}
}
