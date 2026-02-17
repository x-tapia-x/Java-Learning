package Practica_15.Colec_Ejer_02_Cargamentos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_02 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static ArrayList<Cargamento> cargamentos = new ArrayList<>();

	public static void main(String[] args) {
		String nombre, procedencia;
		double precioCoste, precioVenta, rebaja, precio;
		int kilos;

		cargamentos.add(new Cargamento("Pera", "Perú", 19, 1, 2));
		cargamentos.add(new Cargamento("Manzana", "España", 15, 1.2, 2.6));
		cargamentos.add(new Cargamento("Uva", "Brazil", 13, 1.1, 1.4));
		cargamentos.add(new Cargamento("Melon", "México", 15, 1.05, 1.65));
		cargamentos.add(new Cargamento("Mandarina", "China", 0, 2, 3));
		cargamentos.add(new Cargamento("Banana", "Italia", 2, 0.5, 1.5));
		cargamentos.add(new Cargamento("Guanabana", "Alemania", 0, 1.7, 4));

		int opt;
		Cargamento car;
		do {
			System.out.println("1. Alta un Cargamento");
			System.out.println("2. Mostrar info");
			System.out.println("3. Rebajar un Cargamento");
			System.out.println("4. Vender");
			System.out.println("5. Beneficio Almacen");
			System.out.println("6. Borrar Cargamentos con 0kg");
			System.out.println("7. Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();

			int pos;
			sc.nextLine();
			switch (opt) {
			case 1:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Procedencia: ");
				procedencia = sc.nextLine();
				System.out.print("Kilos: ");
				kilos = sc.nextInt();
				System.out.print("Precio Coste: ");
				precioCoste = sc.nextDouble();
				System.out.print("Precio Venta: ");
				precioVenta = sc.nextDouble();
				car = new Cargamento(nombre, procedencia, kilos, precioCoste, precioVenta);
				cargamentos.add(car);
				break;
			case 2:
				Iterator<Cargamento> it = cargamentos.iterator();
				while (it.hasNext()) {
					System.out.println(it.next());
				}
				break;
			case 3:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Procedencia: ");
				procedencia = sc.nextLine();
				Cargamento buscar = new Cargamento(nombre, procedencia);
				pos = cargamentos.indexOf(buscar);
				if (pos == -1) {
					System.out.println("No existe");
				} else {
					System.out.print("Precio rebaja: ");
					rebaja = sc.nextDouble();
					if (cargamentos.get(pos).rebajar(rebaja)) {
						System.out.println("Reabaja hecha con éxito");
					} else {
						System.out.println("Error al aplicar la rebaja");
					}
				}
				break;
			case 4:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("Kilos: ");
				kilos = sc.nextInt();
				pos = 0;
				boolean noEncontrado = true;
				do {
					pos = buscar(cargamentos, nombre, pos);
					if (pos >= 0) {
						if (kilos > cargamentos.get(pos).getKilos()) {
							cargamentos.get(pos).vender(kilos);
							noEncontrado = false;
						}
					} else {
						System.out.println("No encontrado");
					}
				} while (noEncontrado);
				if (pos == -1) {
					System.out.println("No existe");
				} else {
					System.out.print("Kilos: ");
					kilos = sc.nextInt();
					precio = cargamentos.get(pos).vender(kilos);
					if (precio == 0) {
						System.out.println("Error al vender");
					} else {
						System.out.println("VENDIDO AL PRECIO: " + precio + "€");
					}
				}
				break;
			case 5:
				System.out.println("Beneficio: " + Cargamento.getBeneficio());
				break;
			case 6:
				borrarTodosLosCargamentosSinKilos();
				break;
			case 7:
				break;
			default:
			}
		} while (opt != 7);
		System.out.println(" === FIN DEL PROGRAMA === ");
	}

	public static void borrarTodosLosCargamentosSinKilos() {
		for (int i = 0; i < cargamentos.size(); i++) {
			// System.out.println(cargamentos[i].getKilos());
			if (cargamentos.get(i).getKilos() == 0) {
				cargamentos.remove(i);
			}
		}
	}

	public static int buscar(ArrayList<Cargamento> cargamentos, String nombre, int pos) {
		for (int i = pos; i < cargamentos.size(); i++) {
			if (cargamentos.get(i).getNombreFruta().equalsIgnoreCase(nombre))
				return i;
		}
		return -1;
	}
}
