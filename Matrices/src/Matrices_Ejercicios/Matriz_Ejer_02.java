package Matrices_Ejercicios;

import java.util.Scanner;

public class Matriz_Ejer_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int f, c;
		System.out.println("CREAR UNA MATRIZ");
		System.out.print("Filas y columnas: ");
		f = sc.nextInt();
		c = f;

		int matriz[][] = new int[f][c];
		int cont = 0;

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				if (i == j) {
					matriz[i][j] = 1;
				} else {
					matriz[i][j] = 0;
				}
			}
		}

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				System.out.print(matriz[i][j]);
			}
			System.out.println();
		}

		sc.close();
	}

}
