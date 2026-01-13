package Ejemplos_Casting;

import java.util.Locale;
import java.util.Scanner;

public class ejem_casting_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int a = 1, b = 2, c = 3;
		double media;

		media = ((double) a + b + c) / 3;
		System.out.println(media);


		media = (double)(a + b + c) / 3;
		System.out.println(media);
		
		media = (a + b + c) / 3.0;
		System.out.println(media);
		
		sc.close();

	}

}
