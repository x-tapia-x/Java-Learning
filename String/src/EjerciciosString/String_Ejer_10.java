package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		String matricula, nif, codUser;
		int codPostal, telefono;

		do {
			System.out.print("Matricula: ");
			matricula = sc.nextLine();
		} while (!validarMatricula(matricula));

		/*
		 * do { System.out.print("NIF: "); nif = sc.nextLine(); } while
		 * (!validarNif(nif));
		 * 
		 * do { System.out.print("Codigo Postal: "); codPostal = sc.nextInt(); } while
		 * (!validarCP(codPostal));
		 * 
		 * do { System.out.print("Telefono: "); telefono = sc.nextInt(); } while
		 * (!validarTelef(telefono));
		 * 
		 * sc.nextLine();
		 * 
		 * do { System.out.print("Codigo de usuario: "); codUser = sc.nextLine(); }
		 * while (!validarCodUser(codUser));
		 */

		System.out.println("FIN DEL PROGRAMA");

		sc.close();
	}

	public static boolean validarMatricula(String matricula) {
		String regex = "\\d{4}[A-Z]{3}";
		if (!matricula.matches(regex)) {
			return false;
		}
		return true;
	}

	public static boolean validarNif(String nif) {
		String regexDNI = "^\\d{8}[A-Z]$";
		String regexNIE = "^[A-Z]\\d{7}[A-Z]$";
		if (!nif.matches(regexDNI) && !nif.matches(regexNIE)) {
			return false;
		}
		return true;
	}

	public static boolean validarCP(int codPostal) {
		String codP = Integer.toString(codPostal);
		String regex = "^28\\d{3}$";
		if (!codP.matches(regex)) {
			return false;
		}
		return true;
	}

	public static boolean validarTelef(int telef) {
		String telf = Integer.toString(telef);
		String regex = "[679]\\d{8}$";

		if (!telf.matches(regex)) {
			return false;
		}
		return true;
	}

	public static boolean validarCodUser(String codUser) {
		String regex = "^[A-Z][A-Z0-9]{4,9}$";
		if (!codUser.matches(regex)) {
			return false;
		}
		return true;
	}
}
