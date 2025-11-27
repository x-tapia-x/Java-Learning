package Ejemplos_Casting;

import java.util.Locale;
import java.util.Scanner;

public class ejem_casting_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int a = 7;
		long b = 8;
		double c = 23.5;

		b = a; // se puede porque int es más pequeño que long

		// a = b; error porque long es más grande que int, long no entra en int
		a = (int) b; // ahora sí, ahora convierte el long a int lo cual deja entrar en el int
		c = a; // igual, se puede
		// a = c; no se puede

		a = (int) c;
		System.out.println("a: " + a);

		System.out.println("b: " + b);

		System.out.println("c: " + c);

		sc.close();

	}

}
