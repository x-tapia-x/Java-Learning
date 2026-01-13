package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] frecuencias = new int[10];
		boolean continuar = true;
		int num;
		do {
			do {
				System.out.print("Escribe un número: ");
				num = sc.nextInt();
				if (num < 0 || num > 9) {
					System.out.println("Número entre 0 y 9");
				}
			} while (num < 0 || num > 9);
			frecuencias[num]++;
			System.out.println("Continuar?(true/false) ");
			continuar = sc.nextBoolean();
		} while (continuar);

		for (int i = 0; i < frecuencias.length; i++) {
			System.out.println(i + " --> " + frecuencias[i]);
		}

	}

}
