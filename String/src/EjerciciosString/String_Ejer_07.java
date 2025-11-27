package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String cadena;
		char caracter, letra;
		boolean continuar;
		do {
			System.out.print("Escribe una cadena: ");
			cadena = sc.nextLine();
			System.out.print("Escribe una letra: ");
			caracter = sc.nextLine().charAt(0);
			int cont = 0;
			for (int i = 0; i < cadena.length(); i++) {
				letra = cadena.charAt(i);
				if (caracter == letra) {
					cont++;
				}
			}
			System.out.println("Hay " + cont + " " + caracter + " en la cadena");

			System.out.print ("Quieres continuar? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);
		sc.close();
	}

}
