package PracticarArrays;

import java.util.Scanner;

public class PracticarArray_07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] primeros = new int[5];
		int[] segundos = new int[5];
		int[] ambos = new int[5];
		int[] soloPrimeros = new int[5];

		for (int i = 0; i < primeros.length; i++) {
			System.out.print("1." + (i + 1) + " Número: ");
			primeros[i] = sc.nextInt();
		}
		for (int i = 0; i < segundos.length; i++) {
			System.out.print("2." + (i + 1) + " Número: ");
			segundos[i] = sc.nextInt();
		}

		int contAmbos = 0, contSoloP = 0;
		boolean both;
		for (int i = 0; i < primeros.length; i++) {
			both = false;
			for (int j = 0; j < segundos.length; j++) {
				if (primeros[i] == segundos[j]) {
					ambos[contAmbos] = primeros[i];
					contAmbos++;
					both = true;
					break;
				}
			}
			if (!both) {
				soloPrimeros[contSoloP] = primeros[i];
				contSoloP++;
			}
		}

		System.out.println("Ambos");
		for (int i = 0; i < contAmbos; i++) {
			System.out.println(ambos[i]);
		}

		System.out.println("Solo en el primero");
		for (int i = 0; i < contSoloP; i++) {
			System.out.println(soloPrimeros[i]);
		}
	}
}
