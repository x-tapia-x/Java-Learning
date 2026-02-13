package Practica_15.Colec_Ejer_07;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_07 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

	public static void main(String[] args) {
		HashSet<Integer> nums = new HashSet<Integer>();
		HashSet<Integer> otrosNums = new HashSet<Integer>();

		System.out.println("Rellenar numeros: ");
		rellenarNumeros(nums);
		System.out.println("Rellenar Otros Numeros: ");
		rellenarNumeros(otrosNums);

		System.out.println("Mostrar numeros: ");
		mostrarNumeros(nums);
		System.out.println("Mostrar Otros numeros: ");
		mostrarNumeros(otrosNums);

		if (nums.size() > otrosNums.size()) {
			if (esteContiene(nums, otrosNums)) {
				System.out.println("Nums contiene OtrosNums");
			} else {
				System.out.println("No se contienen");
			}
		} else {
			if (esteContiene(otrosNums, nums)) {
				System.out.println("otrosNums contiene nums");
			} else {
				System.out.println("No se contienen");
			}
		}
	}

	public static void rellenarNumeros(HashSet<Integer> numeros) {
		Integer num;
		String sNum;
		do {
			System.out.print("num: ");
			sNum = sc.nextLine();
			if (!sNum.equalsIgnoreCase("FIN")) {

				try {
					num = Integer.parseInt(sNum);
					if (numeros.contains(num)) {
						System.out.println("Ya existe");
					} else {
						if (numeros.add(num)) {
							System.out.println("Número añadido");
						} else {
							System.out.println("No se ha podido añadir");
						}
					}
				} catch (NumberFormatException e) {
					System.out.println("Número no válido");
				}
			}
		} while (!sNum.equalsIgnoreCase("FIN"));
	}

	public static void mostrarNumeros(HashSet<Integer> numeros) {
		for (Integer i : numeros)
			System.out.println(i);
	}

	public static boolean esteContiene(HashSet<Integer> numsMayor, HashSet<Integer> numsMenor) {
		boolean está;
		int cont = 0;
		for (Integer i : numsMayor) {
			está = false;
			for (Integer j : numsMenor) {
				if (i == j) {
					está = true;
					break;
				}
			}
			if (está) {
				cont++;
			}
		}
		if (numsMenor.size() == cont) {
			return true;
		}
		return false;
	}
}
