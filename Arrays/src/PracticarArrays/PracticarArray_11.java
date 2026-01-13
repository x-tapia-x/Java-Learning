package PracticarArrays;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class PracticarArray_11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		int[] numeros = new int[5];

		Arrays.fill(numeros, 5);

		for (int i = 0; i < numeros.length; i++) {
			System.out.println(numeros[i]);
			numeros[i] = r.nextInt(10);
		}
		System.out.println("-------");
		Arrays.sort(numeros);
		for (int i = 0; i < numeros.length; i++) {
			System.out.println(numeros[i]);
		}
		int pos = Arrays.binarySearch(numeros, 1);
		if (pos != -1) {
			System.out.println("Se ha encontrado el número en la posicion: " + pos);
		} else {
			System.out.println("Numero no encontrado");
		}
	}

}
