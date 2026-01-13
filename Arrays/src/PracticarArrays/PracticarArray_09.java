package PracticarArrays;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class PracticarArray_09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		String[] palabras = new String[5];

		Arrays.fill(palabras, "Hola");

		for (int i = 0; i < palabras.length; i++) {
			System.out.println(palabras[i]);
			palabras[i] += r.nextInt(10);
		}
		System.out.println("-------");
		Arrays.sort(palabras);
		for (int i = 0; i < palabras.length; i++) {
			System.out.println(palabras[i]);
		}
		int pos = Arrays.binarySearch(palabras, "Hola1");
		if (pos != -1) {
			System.out.println("Se ha encontrado el número en la posicion: " + pos);
		} else {
			System.out.println("Numero no encontrado");
		}
	}

}
