package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D04_CodeBreakerDrMaligno_V2 {
	public static final String ANSI_CYAN = "\u001B[36m";
	public static final String ANSI_RED = "\u001B[31m";
	public static final String ANSI_BLACK = "\u001B[30m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_ORANGE = "\u001B[38;5;208m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_WHITE = "\u001B[37m";
	public static final String ANSI_RESET = "\u001B[0m";

	public static final String BG_WHITE = "\u001B[47m";
	public static final String BG_BLACK = "\u001B[40m";
	public static final String BG_RED = "\u001B[41m";
	public static final String BG_GREEN = "\u001B[42m";
	public static final String BG_YELLOW = "\u001B[43m";
	public static final String BG_BLUE = "\u001B[44m";
	public static final String BG_PURPLE = "\u001B[45m";
	public static final String BG_CYAN = "\u001B[46m";

	public static void main(String[] args) {
		// falta validar si tiene más de 4 letras recortalo, y si tiene menos llenarlo
		// con ? o quizá volver a pedir que ingrese 4 digitos

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		// String codeRandom = "VNMN";
		String codeRandom = generarCodigo();
		// System.out.println("Codigo generado: " + codeRandom);
		String codigo, c, l;
		int contNoPos, contPos;
		mostrarMenu();
		do {
			System.out.print("Codigo: ");
			codigo = sc.nextLine();
			codigo = codigo.toUpperCase();

			if (codeRandom.equals(codigo)) {
				System.out.println("Has adivinado el código");
				// System.out.println("Codigo generado: " + codeRandom);
				mostrarCodigoConColores(codeRandom);
			} else {
				c = codeRandom;
				String newC = "", intento = "";
				contNoPos = 0;
				contPos = 0;
				char lc, lcr;
				for (int i = 0; i < c.length(); i++) {
					lcr = c.charAt(i);
					lc = codigo.charAt(i);
					if (lcr == lc) {
						contPos++;
						newC += "-";
						intento += "_";
					} else {
						newC += lcr;
						intento += lc;
					}
				}
				c = newC;
				codigo = intento;

				for (int i = 0; i < codigo.length(); i++) {
					l = codigo.substring(i, i + 1); // DUDA: Está bien si trabajo con un character en un String
					if (c.indexOf(l, 0) >= 0) {
						// if (c.indexOf(l, 0) != i) {
						contNoPos++;
						// }
						c = c.replaceFirst(l, "-");
					}
				}

				for (int i = 0; i < contNoPos; i++) {
					System.out.print("X");
				}

				for (int i = 0; i < contPos; i++) {
					System.out.print("*");
				}

				System.out.println();
			}

		} while (!codeRandom.equals(codigo));
		sc.close();
	}

	public static String generarCodigo() {
		String codeRandom = "";
		int numRandom;
		char letra = ' ';
		Random r = new Random();
		for (int i = 1; i <= 4; i++) {
			numRandom = r.nextInt(6) + 1;
			switch (numRandom) {
			case 1:
				letra = 'R';
				break;
			case 2:
				letra = 'A';
				break;
			case 3:
				letra = 'M';
				break;
			case 4:
				letra = 'V';
				break;
			case 5:
				letra = 'N';
				break;
			case 6:
				letra = 'I';
				break;
			}
			codeRandom += letra;
		}
		return codeRandom;
	}

	public static boolean validadLetra(char letra) {
		switch (letra) {
		case 'R':
		case 'A':
		case 'M':
		case 'V':
		case 'N':
		case 'I':
			break;
		default:
			return false;
		}
		return true;
	}

	public static void mostrarMenu() {
		System.out.println("====== Doctor Maligno ======");
		System.out.println("Posibles Colores/letras: ");
		String letras = "RAMVNI";
		char letra;
		System.out.print(BG_WHITE);
		System.out.print(" ");
		for (int i = 0; i < letras.length(); i++) {
			letra = letras.charAt(i);
			switch (letra) {
			case 'R':
				System.out.print(ANSI_RED + "R");
				break;
			case 'A':
				System.out.print(ANSI_BLUE + "A");
				break;
			case 'M':
				System.out.print(ANSI_YELLOW + "M");
				break;
			case 'V':
				System.out.print(ANSI_GREEN + "V");
				break;
			case 'N':
				System.out.print(ANSI_ORANGE + "N");
				break;
			case 'I':
				System.out.print(ANSI_PURPLE + "I");
				break;
			default:
			}
			if (i != letras.length() - 1) {
				System.out.print(ANSI_RESET + BG_WHITE + ANSI_BLACK + " - ");
			}
		}
		System.out.print(" ");
		System.out.println(ANSI_RESET);
	}

	public static void mostrarCodigoConColores(String code) {
		char letra;
		for (int i = 0; i < code.length(); i++) {
			letra = code.charAt(i);
			switch (letra) {
			case 'R':
				System.out.print(ANSI_RED + "R");
				break;
			case 'A':
				System.out.print(ANSI_BLUE + "A");
				break;
			case 'M':
				System.out.print(ANSI_YELLOW + "M");
				break;
			case 'V':
				System.out.print(ANSI_GREEN + "V");
				break;
			case 'N':
				System.out.print(ANSI_ORANGE + "N");
				break;
			case 'I':
				System.out.print(ANSI_PURPLE + "I");
				break;
			default:
			}
		}
		System.out.println();
	}
}
