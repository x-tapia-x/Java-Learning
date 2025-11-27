package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_06_Profe {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String palabra;
		boolean continuar;
		do {
			System.out.print("Escribe una palabra: ");
			palabra = sc.nextLine();

			int cont = 0, tamaño;
			String primera, ultima;
			tamaño = palabra.length();
			for (int i = 0; i < palabra.length(); i++) {
				primera = palabra.substring(i, i + 1);
				ultima = palabra.substring((tamaño - i) - 1, tamaño - i);
				if (primera.equals(ultima)) {
					cont++;
				}
			}

			if (cont == tamaño) {
				System.out.println("Esta palabra se lee al igual al reves y al derecho!");
			} else {
				System.out.println("Una palabra común");
			}
			System.out.println("Otra palabra? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);
		sc.close();
	}

}
