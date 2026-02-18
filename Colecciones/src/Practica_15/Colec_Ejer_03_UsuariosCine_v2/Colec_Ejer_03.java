package Practica_15.Colec_Ejer_03_UsuariosCine_v2;

import java.util.LinkedList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Colec_Ejer_03 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static LinkedList<Usuario> usuarios = new LinkedList<>();

	public static void main(String[] args) {
		int numEntDis;
		Random r = new Random();

		System.out.print("Entradas disponibles: ");
		numEntDis = sc.nextInt();

		Cine cine = new Cine(numEntDis);

		usuarios.add(new Usuario("Geison", 2));
		usuarios.add(new Usuario("Franklin", 3));
		usuarios.add(new Usuario("Karoll", 1));
		usuarios.add(new Usuario("Fabricio", 4));
		usuarios.add(new Usuario("Carlos", 5));
		//usuarios.add(new Usuario("Angel", 3));
		usuarios.add(new Usuario("Dani", 2));

		// System.out.println("Entradas: " + Usuario.getEntradasDisponibles());

		int opt;
		do {
			do {
				System.out.println("Elige una opción: ");
				System.out.println("1. Usuario en cola");
				System.out.println("2. Usuario compra sus entradas");
				System.out.println("3. Usuario Random bandona la cola");
				System.out.println("4. Salir");
				System.out.println("Entradas disponibles: " + cine.getEntrDisp());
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
				if (usuarios.size() > 0) {
					entradas = usuarios.getFirst().getEntradas();
					usuarios.removeFirst();
					numEntDis = cine.comprarEntradas(entradas);
					if (numEntDis > 0) {
						System.out.println("Entradas compradas");
						System.out.println("Entradas disponibles: " + cine.getEntrDisp());
					} else {
						if (numEntDis == 0) {
							System.out.println("Entradas compradas");
							System.out.println("EL cine ha quedado lleno");
							usuarios.clear();
							System.exit(0);
						} else {
							System.out.println("Entradas insuficientes");
						}
					}
				} else {
					System.out.println("ERROR: No hay cola");
				}
				break;
			case 3:
				int alea = r.nextInt();
				usuarios.remove(alea);
				break;
			default:
				for (int i = 0; i < usuarios.size(); i++) {
					System.out.println(usuarios.get(i).toString());
				}
				System.out.println(cine.toString());
				System.out.println("Adios!");
				break;
			}
		} while (opt != 4);
	}

}
