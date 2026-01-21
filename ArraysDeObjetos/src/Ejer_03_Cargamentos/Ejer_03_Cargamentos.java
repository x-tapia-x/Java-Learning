package Ejer_03_Cargamentos;

import java.util.Scanner;

public class Ejer_03_Cargamentos {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		Cargamento cargamentos[] = new Cargamento[10];
		int opcion;
		menu();
		do {
			System.out.print("Opción: ");
			opcion = sc.nextInt();
		} while (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 5 && opcion != 6);
	}

	public static void menu() {
		System.out.println(" ======== Elige una opción ======== ");
		System.out.println(" 1. Dar de alta un cargamento");
		System.out.println(" 2. Mostrar toda la info de todos los cargamentos");
		System.out.println(" 3. Rebajar un cargamento");
		System.out.println(" 4. Vender");
		System.out.println(" 5. Beneficio obtenido");
		System.out.println(" 6. Borrar los cargamentos con 0kg");
	}
}
