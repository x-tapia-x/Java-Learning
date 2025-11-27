package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_20 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		for (int i = 1; i <= 100; i++) {
			if (i % 5 != 0)
				System.out.println(i);
		}

		sc.close();
	}
}
