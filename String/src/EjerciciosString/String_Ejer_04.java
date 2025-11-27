package EjerciciosString;

import java.util.Locale;
import java.util.Scanner;

public class String_Ejer_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String DNI;
		System.out.print("DNI: ");
		DNI = sc.nextLine();
		if (validarDNI(DNI)) {
			if (validarLetraDNI(DNI)) {
				System.out.println("DNI correcto");
			} else {
				System.out.println("Letra no corresponde");
			}
		} else {
			System.out.println("Formato inválido");
		}
		;
		sc.close();
	}

	public static boolean validarDNI(String DNI) {
		String regex = "^\\d{1,8}[A-Z]$";
		if (!DNI.matches(regex)) {
			return false;
		}
		return true;
	}

	public static boolean validarLetraDNI(String DNI) {
		int longitud = DNI.length();
		String numero = DNI.substring(0, longitud - 1);
		String letra = DNI.substring(longitud - 1, longitud);
		String l = "";

		int num = Integer.parseInt(numero);
		int ltranum = num % 23;
		switch (ltranum) {
		case 0:
			l = "T";
			break;
		case 1:
			l = "R";
			break;
		case 2:
			l = "W";
			break;
		case 3:
			l = "A";
			break;
		case 4:
			l = "G";
			break;
		case 5:
			l = "M";
			break;
		case 6:
			l = "Y";
			break;
		case 7:
			l = "F";
			break;
		case 8:
			l = "P";
			break;
		case 9:
			l = "D";
			break;
		case 10:
			l = "X";
			break;
		case 11:
			l = "B";
			break;
		case 12:
			l = "N";
			break;
		case 13:
			l = "J";
			break;
		case 14:
			l = "Z";
			break;
		case 15:
			l = "S";
			break;
		case 16:
			l = "Q";
			break;
		case 17:
			l = "V";
			break;
		case 18:
			l = "H";
			break;
		case 19:
			l = "L";
			break;
		case 20:
			l = "C";
			break;
		case 21:
			l = "K";
			break;
		case 22:
			l = "E";
		}

		if (!letra.equals(l)) {
			return false;
		}
                                                                            
		return true;
	}
}
