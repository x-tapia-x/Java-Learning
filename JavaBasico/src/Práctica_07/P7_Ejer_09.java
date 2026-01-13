package Práctica_07;

import java.util.Locale;
import java.util.Scanner;

public class P7_Ejer_09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num;
		System.out.print("Escibe un número: ");
		num = sc.nextInt();
		bucleNum(num);
		sc.close();
	}

	public static void bucleNum(int num) {
		for (int i = 1; i <= num; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}
}
