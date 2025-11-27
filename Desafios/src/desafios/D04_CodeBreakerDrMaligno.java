package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D04_CodeBreakerDrMaligno {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		Random r = new Random();

		char letra1, letra2, letra3, letra4;
		char letraRndm = ' ', rltra1 = ' ', rltra2 = ' ', rltra3 = ' ', rltra4 = ' ';
		int numRndm, letras = 4;

		for (int i = 1; i <= letras; i++) {
			numRndm = r.nextInt(6) + 1;
			switch (numRndm) {
			case 1:
				letraRndm = 'R';
				break;
			case 2:
				letraRndm = 'A';
				break;
			case 3:
				letraRndm = 'M';
				break;
			case 4:
				letraRndm = 'V';
				break;
			case 5:
				letraRndm = 'N';
				break;
			case 6:
				letraRndm = 'I';
				break;
			}
			if (i == 1) {
				rltra1 = letraRndm;
			} else {
				if (i == 2) {
					rltra2 = letraRndm;
				} else {
					if (i == 3) {
						rltra3 = letraRndm;
					} else {
						rltra4 = letraRndm;
					}

				}
			}
		}

		do {
			do {
				System.out.print("Escribe la primera letra: ");
				letra1 = sc.nextLine().charAt(0);
				letra1 = Character.toUpperCase(letra1);
			} while (!validadLetra(letra1));

			do {
				System.out.print("Escribe la segunda letra: ");
				letra2 = sc.nextLine().charAt(0);
				letra2 = Character.toUpperCase(letra2);
			} while (!validadLetra(letra2));

			do {
				System.out.print("Escribe la tercera letra: ");
				letra3 = sc.nextLine().charAt(0);
				letra3 = Character.toUpperCase(letra3);
			} while (!validadLetra(letra3));
			do {
				System.out.print("Escribe la cuarta letra: ");
				letra4 = sc.nextLine().charAt(0);
				letra4 = Character.toUpperCase(letra4);
				if (letra4 == 'B') {
					System.out.println("Codigo secreto: " + rltra1 + rltra2 + rltra3 + rltra4);
				}
			} while (!validadLetra(letra4));
			System.out.println(letra1 + "" + letra2 + "" + letra3 + "" + letra4);

			// System.out.println(rltra1 + "" + rltra2 + "" + rltra3 + "" + rltra4);

			// System.out.println("EMPIEZA EL JUEGO");
			if (letra1 == rltra1 && letra2 == rltra2 && letra3 == rltra3 && letra4 == rltra4) {
				System.out.println("Has acertado");
			} else {
				if (letra1 != rltra1) {
					if (letra1 == rltra2 || letra1 == rltra3 || letra1 == rltra4) {
						System.out.print("X");
					}
				}

				if (letra1 != letra2) {
					if (letra2 != rltra2) {
						if (letra2 == rltra1 || letra2 == rltra3 || letra2 == rltra4) {
							System.out.print("X");
						}
					}
				}

				if (letra1 != letra2 && letra1 != letra3 && letra2 != letra3) {
					if (letra3 != rltra3) {
						if (letra3 == rltra1 || letra3 == rltra2 || letra3 == rltra4) {
							System.out.print("X");
						}
					}
				}

				if (letra1 != letra2 && letra1 != letra3 && letra1 != letra4 && letra2 != letra3 && letra2 != letra4
						&& letra3 != letra4) {
					if (letra4 != rltra4) {
						if (letra4 == rltra1 || letra4 == rltra2 || letra4 == rltra3) {
							System.out.print("X");
						}
					}
				}

				if (letra1 == rltra1) {
					System.out.print("*");
				}
				if (letra2 == rltra2) {
					System.out.print("*");
				}
				if (letra3 == rltra3) {
					System.out.print("*");
				}
				if (letra4 == rltra4) {
					System.out.print("*");
				}
			}
			System.out.println();
			
		} while (letra1 != rltra1 || letra2 != rltra2 || letra3 != rltra3 || letra4 != rltra4);
		sc.close();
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
}
