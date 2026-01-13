package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num, r;
		System.out.print("Introduce un número: ");
		num = sc.nextInt();

		for (int i = num; i >= 1; i--) {
			r = num - i;
			for (int k = 1; k <= r; k++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}

		sc.close();
	}
}
