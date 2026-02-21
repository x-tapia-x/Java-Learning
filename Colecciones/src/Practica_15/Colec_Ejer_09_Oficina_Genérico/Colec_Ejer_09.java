package Practica_15.Colec_Ejer_09_Oficina_Genérico;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_09 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

	public static void main(String[] args) {

		HashSet<String> paises = new HashSet<String>(); // arrayList
		LinkedList<Carta> cartas = new LinkedList<>();
		ArrayList<Carta> excluidas = new ArrayList<Carta>();
		HashMap<String, ArrayList<Carta>> cartasClasificadas = new HashMap<String, ArrayList<Carta>>();

		String pais;

		// cartasClasificadas.put("Alemania", null);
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

		System.out.println(" ---- Paises Destino ---- ");
		for (String p : paises)
			System.out.println(" - " + p);

		String nombre, ciudad;
		boolean excluida;
		int opt;

		// cartas.add(new Carta("Sofía", "Italia", "Roma"));
		// cartas.add(new Carta("Luciana", "Colombia", "Medellín"));
		// cartas.add(new Carta("Aurora", "Italia", "Venecia"));
		// cartas.add(new Carta("Isabel", "Colombia", "Bogotá"));
		// cartas.add(new Carta("Giulia", "Italia", "Siena"));
		// cartas.add(new Carta("Louise", "Francia", "París"));
		// cartas.add(new Carta("Matteo", "Alemania", "Berlín"));
		// cartas.add(new Carta("Léo", "Francia", "Marsella"));
		// cartas.add(new Carta("Fiona", "Francia", "Nantes"));

		// cartas.add(new Carta("Leonardo", "Italia", "Roma"));
		// cartas.add(new Carta("Andrés", "Colombia", "Bogotá"));

		do {
			System.out.println("1. Guarda carta ordenada");
			System.out.println("2. Clasificar Cartas");
			System.out.println("3. Mostrar Colecciones");
			System.out.println("4. Salir");
			do {
				System.out.print("Opcíon: ");
				opt = sc.nextInt();
			} while (opt < 1 || opt > 4);
			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Pais: ");
				pais = sc.nextLine();
				excluida = !paises.contains(pais);
				System.out.print("Ciudad: ");
				ciudad = sc.nextLine();
				if (!excluida) {
					int pos = buscarCartaNombre(cartas, nombre);
					// System.out.println("pos: " + pos);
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
				cartasClasificadas = new HashMap<String, ArrayList<Carta>>();
				// lo creo INICIALIZO OTRA VEZ para se cree una nueva clasificación
				// A no ser que solo se quiera que solo se añada a la clasificación
				// QUE NO CREO
				for (int i = 0; i < cartas.size(); i++) {
					pais = cartas.get(i).getPais();
					if (cartasClasificadas.containsKey(pais)) {
						cartasClasificadas.get(pais).add(cartas.get(i));
						// tengo entendido que ahí le pasa el valor referencia
					} else {
						ArrayList<Carta> clasif = new ArrayList<Carta>();
						clasif.add(cartas.get(i));
						cartasClasificadas.put(pais, clasif);
					}
				}
				System.out.println("--> Clasificadas");
				mostrarHMconAL(cartasClasificadas);
				break;
			case 3:
				System.out.println("--> Incluidas: ");
				// Utilidades.imprimirColección(cartas);
				
				System.out.println();
				System.out.println("--> Excluidas: ");
				mostrarAL(excluidas);
				System.out.println();
				System.out.println("--> Clasificadas");
				mostrarHMconAL(cartasClasificadas);
				break;
			default:
			}
		} while (opt != 4);
		System.out.println(" === FIN DEL PROGRAMA");
	}

	public static int buscarCartaNombre(LinkedList<Carta> LL, String nombre) {
		int i, pos;
		// i es la posicion de cada carta en el array
		// pos es Solo para comprobar si el compareTo devuelve un positivo
		for (i = 0; i < LL.size(); i++) {
			// Busca si alguno es positivo // tiene que ir antes que el actual
			pos = LL.get(i).getNombre().compareToIgnoreCase(nombre);
			// System.out.println(pos);
			if (pos >= 0) {
				// retorna la posicion donde deberia estar nombre
				return i;
			}
		}
		// si no lo ha encontrado quiere decir que debe estar al final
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

	public static void mostrarHMconAL(HashMap<String, ArrayList<Carta>> HM) {
		for (String clave : HM.keySet()) {
			System.out.println(clave + ": ");
			for (int i = 0; i < HM.get(clave).size(); i++) {
				System.out.println(HM.get(clave).get(i));
			}
		}
	}

	// Carta [nombre=Geison, ciudad=Roma, pais=Italia]
	// Carta [nombre=Karoll, ciudad=Medellin, pais=Colombia]
	// Carta [nombre=Luis, ciudad=Madrid, pais=Italia]
	// Carta [nombre=Samanta, ciudad=buenos, pais=Argentina]
	// Carta [nombre=Tatiana, ciudad=madrid, pais=España]
	// Carta [nombre=Zara, ciudad=hola, pais=Alemania]
	// Carta [nombre=Zully, ciudad=aja, pais=Alemania]

}
