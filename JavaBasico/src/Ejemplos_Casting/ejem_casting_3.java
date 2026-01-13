package Ejemplos_Casting;

import java.util.Locale;
import java.util.Scanner;

public class ejem_casting_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char letra = 'b';

		int a;

		a = (int) letra;

		System.out.println("Valor: " + a);
		
		letra = (char)(a-32);
		System.out.println("Valor: " + letra);

		sc.close();

	}

}
