package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		int num, m1000, d500, c100, l50, x10, v5, i1;
		System.out.print("Escribe un número: ");
		num = sc.nextInt();
		m1000 = num / 1000;
		d500 = (num % 1000) / 500;
		c100 = ((num % 1000) % 500) / 100;
		l50 = (((num % 1000) % 500) % 100) / 50;
		x10 = ((((num % 1000) % 500) % 100) % 50) / 10;
		v5 = (((((num % 1000) % 500) % 100) % 50) % 10) / 5;
		i1 = ((((((num % 1000) % 500) % 100) % 50) % 10) % 5) / 1;
		// int r5000 = (num % 1000) % 500;
		// int r100 = ((num % 1000) / 500) % 100;
		// int r5 = ((((num % 100) % 50) % 10) % 5) % 1;
		
		if (m1000 > 0) {
			for (int j = 1; j <= m1000; j++) {
				System.out.print("M");
			}
		}
		if (d500 > 0) {
			if (c100 != 4) {
				for (int j = 1; j <= d500; j++) {
					System.out.print("D");
				}
			}
		}
		if (c100 > 0) {
			if (c100 == 4) {
				if (d500 == 1) {
					System.out.print("CM");
				} else {
					System.out.print("CD");
				}
			} else {
				for (int j = 1; j <= c100; j++) {
					System.out.print("C");
				}
			}
		}
		if (l50 > 0) {
			if (x10 != 4) {
				for (int j = 1; j <= l50; j++) {
					System.out.print("L");
				}
			}
		}
		
		if (x10 > 0) {
			if (x10 == 4) {
				if (l50 == 1) {
					System.out.print("XC");
				} else {
					System.out.print("XL");
				}
			} else {
				for (int j = 1; j <= x10; j++) {
					System.out.print("X");
				}
			}
		}
		
		if (v5 > 0) {
			if (i1 != 4) {
				for (int j = 1; j <= v5; j++) {
					System.out.print("V");
				}
			}
		}
		
		if (i1 > 0) {
			if (i1 == 4) {
				if (v5 == 1) {
					System.out.print("IX");
				} else {
					System.out.print("IV");
				}
			} else {
				for (int j = 1; j <= i1; j++) {
					System.out.print("I");
				}
			}
		}

		// 1000 --> M
		// 500 --> D
		// 100 --> C
		// 50 --> L
		// 10 --> X
		// 6 --> VI
		// 5 --> V
		// 4 --> IV
		// 1 --> I
		sc.close();
	}
}
