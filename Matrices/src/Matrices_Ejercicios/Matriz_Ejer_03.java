package Matrices_Ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Matriz_Ejer_03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Random r = new Random();
		int f = r.nextInt(6);
		int c = r.nextInt(6);
		int matriz[][] = new int[f][c];
		int transpuesta[][] = new int[f][c];
		int num = r.nextInt(10);

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				matriz[i][j] = num;
			}
		}
		// 1 7 4
		// 5 0 2
		// 3 4 8

		// 1 5 3
		// 7 0 4
		// 4 2 8
		for (int i = 0; i < transpuesta.length; i++) {
		}

		sc.close();
	}

}
