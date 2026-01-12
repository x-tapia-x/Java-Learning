package PracticarArrays;

import java.util.Scanner;
import java.util.Arrays;

public class PracticarArray_04 {

	public static void main(String[] args) {
		/*
		 * Programa que lee 5 nombres de personas. Introducirlos en un array y
		 * ordenarlos alfabéticamente (usar método sort de la clase Arrays). Llevad otro
		 * array con el número de ventas de cada uno de ellos, inicialmente cero.
		 * Comprobar si otro nombre introducido después se encuentra entre esos 5.
		 */

		Scanner sc = new Scanner(System.in);

		String[] nombres = new String[5];
		for (int i = 0; i < nombres.length; i++) {
			System.out.print((i + 1) + ". Nombre: ");
			nombres[i] = sc.nextLine();
		}
		Arrays.sort(nombres);

		int[] ventas = new int[5];
		for (int i = 0; i < ventas.length; i++) {
			System.out.print((i + 1) + ". venta: ");
			ventas[i] = sc.nextInt();
		}
		sc.nextLine();
		String otroNombre;
		System.out.println("Introduce otro Nombre: ");
		otroNombre = sc.nextLine();
		int pos = buscarStringArray(nombres, otroNombre);
		if (pos == -1) {
			System.out.println(otroNombre + " no está entre los comerciales");
		} else {
			System.out.println(otroNombre + " encontrado en " + pos);
		}

	}

	public static int buscarStringArray(String[] array, String cadena) {
		for (int i = 0; i < array.length; i++) {
			if (array[i].equals(cadena)) {
				return i;
			}
		}
		return -1;
	}
}
