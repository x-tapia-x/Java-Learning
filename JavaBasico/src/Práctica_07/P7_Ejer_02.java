package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int cifras, num;

		System.out.print("Escribe un número: ");
		num = sc.nextInt();

		cifras = contarCifras(num);
		System.out.println("Teiene "+cifras+" cifras");
		sc.close();
	}

	public static int contarCifras(int num) {
		int cont = 0;
		do {
			if (num <= 0) {
				break;
			} else {
				cont++;
			}
			num = num / 10;
		} while (num > 0);
		return cont;
	}
}
