package Matrices_Ejercicios;

import java.util.Scanner;
import java.util.Random;

public class Matriz_Ejer_05_Barcos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		int f = 8, c = 8;
		int barcoDe1 = 3, barcoDe2 = 2, barcoDe3 = 1;
		int matrizBarcos[][] = new int[f][c];
		char matrizJugador[][] = new char[f][c];
		int fB, cB;
		boolean continuar = true;

		for (int i = 0; i < barcoDe1; i++) {
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				System.out.println(fB + " " + cB);

				if (matrizBarcos[f][c] != 0) {
					if (comprobarCercanos(fB, cB, matrizBarcos)) {
						continuar = true;
					} else {
						System.out.println("Están cerca, creamos otros");
						continuar = false;
					}
				} else {
					continuar = false;
				}
			} while (!comprobarCercanos(fB, cB, matrizBarcos));
		}

		sc.close();
	}

	public static boolean comprobarCercanos(int fila, int columna, int matrizBarcos[][]) {
		try {
			if (matrizBarcos[fila - 1][columna] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila + 1][columna] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila][columna - 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila][columna + 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila + 1][columna + 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila - 1][columna + 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila + 1][columna - 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}

		try {
			if (matrizBarcos[fila - 1][columna - 1] != 0) {
				return false;
			}
		} catch (ArrayIndexOutOfBoundsException e) {

		}
		return true;
	}
}
