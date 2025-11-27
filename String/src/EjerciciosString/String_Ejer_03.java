package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String nombre, primerApellido, codigo;
		boolean continuar;

		do {
			System.out.print("Escribe tu nombre: ");
			nombre = sc.nextLine();
			System.out.print("Escribe tu primer apellido: ");
			primerApellido = sc.nextLine();

			nombre = nombre.toUpperCase();
			primerApellido = primerApellido.toUpperCase();

			if (primerApellido.length() >= 3) {
				codigo = generarCodigo(nombre, primerApellido);
			} else {
				String segundoApellido;
				System.out.print("Escribe tu segundo apellido: ");
				segundoApellido = sc.nextLine();
				segundoApellido = segundoApellido.toUpperCase();

				if (segundoApellido.length() >= 3) {
					codigo = generarCodigo(nombre, segundoApellido);
				} else {
					if (primerApellido.length() >= segundoApellido.length()) {
						codigo = generarCodigo(nombre, primerApellido);
					} else {
						codigo = generarCodigo(nombre, segundoApellido);
					}
				}
			}
			System.out.println("El codigo es: " + codigo);
			System.out.print("Quieres hacer otro codigo? (true/false): ");
			continuar = sc.nextBoolean();
			sc.nextLine();
			System.out.println();
		} while (continuar);
		sc.close();
	}

	public static String generarCodigo(String nombre, String apellido) {
		String codigo;

		if (apellido.length() >= 3) {
			codigo = nombre.charAt(0) + apellido.substring(0, 3);
		} else {
			codigo = nombre.charAt(0) + apellido.substring(0, apellido.length());
		}

		return codigo;
	}
}
