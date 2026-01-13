package ejercicios_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Examen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] t1 = new int[10];
		int[] t2 = new int[10];
		int temp = 0, cont1 = 0, cont2 = 0;
		for (int i = 0; i < 10; i++) {
			System.out.print("Temperatura: ");
			temp = sc.nextInt();
			if (temp >= 0) {
				t1[cont1] = temp;
				cont1++;
			} else {
				t2[cont2] = temp;
				cont2++;
			}
		}
		
		Arrays.sort(t1, 0, cont1);
		Arrays.sort(t2, 0, cont2);

		System.out.print("Temperatura a buscar: ");
		temp = sc.nextInt();
		if (estaAqui(t1, temp)) {
			System.out.println("En la primera");
		} else {
			if (estaAqui(t2, temp)) {
				System.out.println("En la segunda");
			} else {
				System.out.println("En ninguno");
			}
		}

	}

	public static boolean estaAqui(int[] array, int n) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == n) {
				return true;
			}
		}
		return false;
	}
}
