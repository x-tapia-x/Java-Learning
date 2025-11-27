package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int cantidad, cont = 0, num = 1, contPr = 0;

		System.out.print("Ingresa la cantidad de números primos que quieres ver: ");
		cantidad = sc.nextInt();

		while (cont < cantidad) {
			num++;
			for (int i = 1; i <= num; i++) {
				if (num % i == 0) {
					contPr++;
					if (contPr == 3) {
						break;
					}
				}
			}
			if (contPr <= 2) {
				System.out.println(num);
				cont++;
			}
			contPr = 0;

		}
		
		int a = 5;
		int b = 2;
		double c = a / b;
		System.out.println(c);
		sc.close();
		sc.close();
	}
}
