package Matrices_Ejercicios;

import java.util.Scanner;
import java.util.Random;

public class Matriz_Ejer_05_Barcos {

	static Scanner sc = new Scanner(System.in);
	static Random r = new Random();

	public static void main(String[] args) {

		int f = 8, c = 8;
		char matrizJugador[][] = new char[f][c];
		int matrizBarcos[][] = new int[f][c];

		int filaJugador = -1, columnaJugador = -1;
		boolean continuar;

		crearBarcos(f, c, matrizBarcos);

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				System.out.print(matrizBarcos[i][j] + " - ");
			}
			System.out.println();
		}

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				System.out.print(matrizJugador[i][j] + " - ");
			}
			System.out.println();
		}

		int cont = 0;
		do {
			continuar = false;
			do {
				System.out.print("Ingresa una fila y columna(f-c): ");
				String cadena = sc.nextLine();
				int pos = cadena.indexOf("-", 1);
				if (pos != -1 && cadena.length() == 3) {
					String datos[] = cadena.split("-");
					try {
						filaJugador = Integer.parseInt(datos[0]);
						columnaJugador = Integer.parseInt(datos[1]);
						continuar = true;
					} catch (NumberFormatException e) {
						System.out.println("No son números");
					}
				}
			} while (!continuar);

			cont++;
			System.out.println(filaJugador);
			System.out.println(columnaJugador);
			if (matrizBarcos[filaJugador][columnaJugador] == 1) {
				if (comprobarBarcos(filaJugador, columnaJugador, f, c, matrizBarcos, 1))
					matrizJugador[filaJugador][columnaJugador] = 'H';
				else {
					matrizJugador[filaJugador][columnaJugador] = 'T';
				}
			} else {
				matrizJugador[filaJugador][columnaJugador] = 'A';
			}

			for (int i = 0; i < f; i++) {
				for (int j = 0; j < c; j++) {
					System.out.print(matrizJugador[i][j] + " - ");
				}
				System.out.println();
			}
		} while (cont <= 5);
		sc.close();
	}

	public static void crearBarcos(int f, int c, int matrizBarcos[][]) {
		int barcoDe1 = 3, barcoDe2 = 2, barcoDe3 = 1;

		int fB, cB, masFila = 0, masColumna = 0;
		boolean continuar;
		for (int i = 0; i < barcoDe3; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);

				try {
					if (comprobarBarcos(fB, cB, f, c, matrizBarcos, 2)) {
						masFila = r.nextInt(2);
						if (masFila == 1) {
							masColumna = 0;
						} else {
							masColumna = 1;
						}
						if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos, 2)) {
							if (masFila == 1) {
								masFila++;
							} else {
								masColumna++;
							}
							if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos, 2)) {
								continuar = true;
							}
						}
					}
				} catch (ArrayIndexOutOfBoundsException e) {
					// System.out.println("Sobrepasa");
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
			matrizBarcos[fB + masFila][cB + masColumna] = 1;
			matrizBarcos[fB + masFila / 2][cB + masColumna / 2] = 1;
		}

		for (int i = 0; i < barcoDe2; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);
				try {
					if (comprobarBarcos(fB, cB, f, c, matrizBarcos, 2)) {
						masFila = r.nextInt(2);
						if (masFila == 1) {
							masColumna = 0;
						} else {
							masColumna = 1;
						}
						if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos, 2)) {
							continuar = true;
						}
					}
				} catch (ArrayIndexOutOfBoundsException e) {
					// System.out.println("Sobrepasa");
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
			matrizBarcos[fB + masFila][cB + masColumna] = 1;
		}

		for (int i = 0; i < barcoDe1; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);

				if (comprobarBarcos(fB, cB, f, c, matrizBarcos, 1)) {
					continuar = true;
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
		}

	}

	public static boolean comprobarBarcos(int fila, int columna, int fMax, int cMax, int matrizBarcos[][],
			int tamBarco) {
		if (matrizBarcos[fila][columna] != 0) {
			// System.out.println("Está ocupado");
			return false;
		}
		if (!comprobarCarcano(fila - 1, columna, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila - 1, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila - 1, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		return true;
	}

	public static boolean comprobarCarcano(int fila, int columna, int fMax, int cMax, int matrizBarcos[][]) {
		if (fila >= 0 && columna >= 0 && fila < fMax && columna < cMax) {
			if (matrizBarcos[fila][columna] != 0) {
				return false;
			}
		}
		return true;
	}

}
