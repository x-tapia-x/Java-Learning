package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int calibre = 0, tipoA = 0, tipoB = 0, tipoC = 0;
		do {
			System.out.print("Ingresa el calibre de la fresa: ");
			calibre = sc.nextInt();
			if(calibre == 0) {
				break;
			}else if (calibre <= 3) {
				tipoA++;
			} else if (calibre <= 5) {
				tipoB++;
			} else if(calibre >5){
				tipoC++;
			}
		} while (calibre != 0);

		if (tipoA > 0) {
			System.out.println("Cagoria A: " + tipoA);
		} else {
			System.out.println("No hay frutas de la categoria A");
		}

		if (tipoB > 0) {
			System.out.println("Cagoria B: " + tipoB);
		} else {
			System.out.println("No hay frutas de la categoria B");
		}

		if (tipoC > 0) {
			System.out.println("Cagoria C: " + tipoC);
		} else {
			System.out.println("No hay frutas de la categoria C");
		}
		sc.close();
	}
}
