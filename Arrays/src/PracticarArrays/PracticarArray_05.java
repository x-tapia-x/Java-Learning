package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_05 {

	public static void main(String[] args) {
		/*
		 * Queremos llevar las ventas de 6 comerciales. Primero anota el nombre de los
		 * comerciales. Después, mientras lo desee el usuario lee el nombre de comercial
		 * y las unidades vendidas por éste y acumúlalas. Al finalizar muestra por cada
		 * comercial el número de ventas realizadas.
		 */

		Scanner sc = new Scanner(System.in);

		String[] comerciales = { "Karoll", "Geison", "Franklin", "Jenny", "Carlos", "Fabricio" };

		/*
		 * String[] comerciales = new String[6]; for (int i = 0; i < comerciales.length;
		 * i++) { System.out.println("Comercial Nº" + i + ": "); comerciales[i] =
		 * sc.nextLine(); }
		 */
		String continuar = "si";
		String comercial;
		int unidades, pos;
		int[] unidVendidas = new int[6];
		do {
			System.out.print("Comercial: ");
			comercial = sc.nextLine();

			System.out.print("Unidades: ");
			unidades = sc.nextInt();
			sc.nextLine();
			pos = buscarStringArray(comerciales, comercial);

			if (pos != -1) {
				unidVendidas[pos] += unidades;
			} else {
				System.out.println("No se ha encontrado el comercial");
			}
			System.out.print("Quieres seguir anotando Unidades Vendidas?(si/no): ");
			continuar = sc.nextLine();
		} while (continuar.equalsIgnoreCase("si"));

		for (int i = 0; i < unidVendidas.length; i++) {
			System.out.println(comerciales[i] + " vendió " + unidVendidas[i]);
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
