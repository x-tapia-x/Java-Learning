package Ejer_02_Garajes;

import java.util.Scanner;

public class Ejer_02_Garajes {
	static Scanner sc = new Scanner(System.in);
	static Garaje garajes[] = new Garaje[5];

	public static void main(String[] args) {

		int m2, planta;
		for (int i = 0; i < garajes.length; i++) {
			System.out.print("m2: ");
			m2 = sc.nextInt();
			System.out.print("Planta: ");
			planta = sc.nextInt();
			garajes[i] = new Garaje(m2, planta);
			garajes[i].mostrarInfoGaraje();
			System.out.println();
		}

		boolean seguir = false;
		do {
			opcionesMenu();
			System.out.print("¿Quieres usar el menu, otra vez?: ");
			seguir = sc.nextBoolean();
		} while (seguir);
	}

	public static void menu() {
		System.out.println(" ======== Elige una opción ======== ");
		System.out.println(" 1. Alquilar un garaje");
		System.out.println(" 2. Mostrar el precio de alquiler de un garaje");
		System.out.println(" 3. Mostrar la info de garajes libres");
		System.out.println(" 4. Subir el precio de un garaje");
		System.out.println(" 5. Mostrar los beneficios");
	}

	public static int buscarGaraje() {
		System.out.println("Número Garaje: ");
		int ng = sc.nextInt();

		for (int i = 0; i < garajes.length; i++) {
			if (garajes[i].getNumId() == ng) {
				return i;
			}
		}
		return -1;
	}

	public static void opcionesMenu() {
		int opcion;
		menu();
		do {
			System.out.print("Opción: ");
			opcion = sc.nextInt();
		} while (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 5);
		int posG;
		switch (opcion) {
		case 1:
			posG = buscarGaraje();
			if (posG >= 0) {
				if (garajes[posG].alquilar()) {
					System.out.println("Alquilado correctamente");
				} else {
					System.out.println("Ya está alquilado");
				}
			} else {
				System.out.println("Garaje no encontrado");
			}
			break;
		case 2:
			posG = buscarGaraje();
			if (posG >= 0) {
				System.out.println(garajes[posG].getPrecioAlq());
			} else {
				System.out.println("Garaje no encontrado");
			}
			break;
		case 3:
			for (int i = 0; i < garajes.length; i++) {
				if (!garajes[i].estaAlquilado()) {
					garajes[i].mostrarInfoGaraje();
				}
			}
			break;
		case 4:
			System.out.print("Introduce porcentaje: ");
			int porcentaje = sc.nextInt();
			posG = buscarGaraje();
			if (posG >= 0) {
				// if (garajes[posG].alquilar()) {
				if (garajes[posG].subirPrecioAlq(porcentaje)) {
					System.out.println("Subida de precio realizada");
				} else {
					System.out.println("El garaje está alquilado. No se puede subir el precio");
				}
				// } else {
				// System.out.println("El garaje está alquilado. No se puede subir el precio");
				// }
			} else {
				System.out.println("Garaje no encontrado");
			}
			break;
		case 5:
			System.out.println("Ganancia total: " + Garaje.gananciaTotal);
			break;
		}
	}
}
