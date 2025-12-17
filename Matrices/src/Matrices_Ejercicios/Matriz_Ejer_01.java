package Matrices_Ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Matriz_Ejer_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int f = 5, c = 4;
		int num;
		int matriz[][] = new int[f][c];
		int max = 0, min = Integer.MAX_VALUE;

		Random r = new Random();

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				// System.out.print("Numero: ");
				// num = sc.nextInt();
				// matriz[i][j] = num;
				matriz[i][j] = r.nextInt(90) + 10;

			}
		}

		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				num = matriz[i][j];
				if (num > max) {
					max = num;
				}
				if (num < min) {
					min = num;
				}
				System.out.print("F(" + i + ") C(" + j + "): " + num + "\t");
			}
			System.out.println();
		}
		System.out.println("Máximo: " + max);
		System.out.println("Minimo: " + min);

		sc.close();
	}

}
