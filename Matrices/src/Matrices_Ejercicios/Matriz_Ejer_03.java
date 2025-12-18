package Matrices_Ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Matriz_Ejer_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Random r = new Random();
		int f = r.nextInt(5) + 2;
		int c = r.nextInt(5) + 2;
		int matriz[][] = new int[f][c];
		int transpuesta[][] = new int[c][f];
		int num;

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				num = r.nextInt(10);
				matriz[i][j] = num;
			}
		}

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}

		System.out.println("Transpuesta: ");
		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				num = matriz[i][j];
				transpuesta[j][i] = num;
			}
		}
		for (int i = 0; i < c; i++) {
			for (int j = 0; j < f; j++) {
				System.out.print(transpuesta[i][j] + " ");
			}
			System.out.println();
		}
		sc.close();
	}

}
