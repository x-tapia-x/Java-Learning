package Practica_15.Colec_Ejer_03_UsuariosCine;

import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_03 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static LinkedList<Usuario> usuarios = new LinkedList<>();

	public static void main(String[] args) {
		int numEntDis;
		System.out.print("Entradas disponibles: ");
		numEntDis = sc.nextInt();

		Usuario.setEntradasDisponibles(numEntDis);

		// System.out.println("Entradas: " + Usuario.getEntradasDisponibles());

		int opt;
		do {
			do {
				System.out.println("Elige una opción: ");
				System.out.println("1. Usuario en cola");
				System.out.println("2. Usuario compra sus entradas");
				System.out.println("3. Usuario Random bandona la cola");
				System.out.println("4. Salir");
				System.out.print("Opción: ");
				opt = sc.nextInt();
			} while (opt < 0 || opt > 4);

			String nombre;
			int entradas;
			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Entradas: ");
				entradas = sc.nextInt();
				usuarios.add(new Usuario(nombre, entradas));
				break;
			case 2:
				
				break;
			case 3:

				break;
			default:
				for (int i = 0; i < usuarios.size(); i++) {
					System.out.println(usuarios.get(i).toString());
				}
				System.out.println("Adios!");
				break;
			}
		} while (opt != 4);
	}

}
