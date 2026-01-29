package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String cad1 = "Pedro";
		String cad2 = "Juan";

		if (cad1 == cad2)
			System.out.println("1. Iguales");

		cad1 = cad2;

		if (cad1 == cad2)
			System.out.println("2. Iguales");
		// cad1 = cad1 + "h";
		cad2 = cad2.toUpperCase();

		if (cad1 == cad2)
			System.out.println("3. Iguales");
		System.out.println(cad1);
		System.out.println(cad2);

		sc.close();
	}

}
