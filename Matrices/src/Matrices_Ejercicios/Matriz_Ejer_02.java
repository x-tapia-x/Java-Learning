package Matrices_Ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Matriz_Ejer_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int f, c;
		System.out.println("CREAR UNA MATRIZ");
		System.out.print("Filas: ");
		f = sc.nextInt();
		System.out.print("Columna: ");
		c = sc.nextInt();

		int matriz[][] = new int[f][c];
		
		sc.close();
	}

}
