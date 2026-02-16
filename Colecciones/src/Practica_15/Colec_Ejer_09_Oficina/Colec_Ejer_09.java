package Practica_15.Colec_Ejer_09_Oficina;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_09 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

	public static void main(String[] args) {

		HashSet<String> paises = new HashSet<String>();
		LinkedList<Carta> cartas = new LinkedList<>();
		ArrayList<Carta> excluidas = new ArrayList<Carta>();
		// HashMap<String, ArrayList>= new HashMap<String, ArrayList>(); 

		String pais;
		paises.add("Alemania");
		paises.add("Italia");
		paises.add("Ecuador");
		paises.add("Colombia");
		paises.add("Rusia");
		paises.add("Francia");
		paises.add("España");
		paises.add("China");
		paises.add("Argentina");
		paises.add("Chile");

		for (int i = paises.size(); i < 10; i++) {
			System.out.print("Pais destino Nº" + (i + 1) + ": ");
			pais = sc.nextLine();

			if (!paises.add(pais)) {
				System.out.println("Ya existe");
				i--;
			}
		}

		// linkedList en orden alfabetico;

		System.out.println(" ---- Paises Destino ---- ");
		for (String p : paises)
			System.out.println(" - " + p);

		String nombre, ciudad;
		boolean excluida;
		int opt;

		System.out.println("1. Guarda carta ordenada");
		System.out.println("2. Clasificar Cartas");
		System.out.println("3. Mostrar Colecciones");
		System.out.println("4. Salir");
		do {
			System.out.print("Opcíon: ");
			opt = sc.nextInt();
			switch (opt) {
			case 1:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Pais: ");
				pais = sc.nextLine();
				excluida = !paises.contains(pais);
				System.out.print("Ciudad: ");
				ciudad = sc.nextLine();
				if (!excluida) {
					int pos = buscarCartaNombre(cartas, nombre);
					System.out.println("pos: " + pos);
					cartas.add(pos, new Carta(nombre, pais, ciudad));
					System.out.println("--> Incluidas: ");
					mostrarLL(cartas);
				} else {
					System.out.println("Pais de destino incorrecto");
					excluidas.add(new Carta(nombre, pais, ciudad));
					System.out.println("--> Excluidas: ");
					mostrarAL(excluidas);
				}
				break;
			case 2:
				
				break;
			case 3:
				System.out.println("--> Incluidas: ");
				mostrarLL(cartas);
				System.out.println("--> Excluidas: ");
				mostrarAL(excluidas);
				break;
			default:
			}
		} while (opt != 4);
		System.out.println(" === FIN DEL PROGRAMA");
	}

	public static int buscarCartaNombre(LinkedList<Carta> LL, String nombre) {
		int i, pos;
		for (i = 0; i < LL.size(); i++) {
			pos = LL.get(i).getNombre().compareToIgnoreCase(nombre);
			System.out.println(pos);
			if (pos >= 0) {
				return i;
			}
		}
		return LL.size();
	}

	public static void mostrarLL(LinkedList<Carta> LL) {
		for (int i = 0; i < LL.size(); i++) {
			System.out.println(LL.get(i).toString());
		}
	}

	public static void mostrarAL(ArrayList<Carta> AL) {
		for (int i = 0; i < AL.size(); i++) {
			System.out.println(AL.get(i));
		}
	}

}
