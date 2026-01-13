package PracticarArrays;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class PracticarArray_10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		char[] caracterres = new char[5];

		Arrays.fill(caracterres, 'a');

		for (int i = 0; i < caracterres.length; i++) {
			System.out.println(caracterres[i]);
			switch (r.nextInt(10)) {
			case 1:
				caracterres[i] = 'a';
				break;
			case 2:
				caracterres[i] = 'b';
				break;
			case 3:
				caracterres[i] = 'c';
				break;
			case 4, 5:
				caracterres[i] = 'd';
				break;
			case 6:
				caracterres[i] = 'e';
				break;
				default: 
					caracterres[i] = 'z';
					break;
			}
		}
		System.out.println("-------");
		Arrays.sort(caracterres);
		for (int i = 0; i < caracterres.length; i++) {
			System.out.println(caracterres[i]);
		}
		int pos = Arrays.binarySearch(caracterres, 'c');
		if (pos > -1) {
			System.out.println("Se ha encontrado el número en la posicion: " + pos);
		} else {
			System.out.println("Numero no encontrado");
		}
	}

}
