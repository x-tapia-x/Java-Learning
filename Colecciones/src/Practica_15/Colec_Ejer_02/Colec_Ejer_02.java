package Practica_15.Colec_Ejer_02;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_02 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static ArrayList<Cargamento> cargamentos = new ArrayList<>();

	public static void main(String[] args) {
		String nombre, procedencia;
		double precioCoste, precioVenta;
		int kilos;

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

			switch (opt) {
			case 1:
				System.out.println("Nombre: ");
				nombre = sc.nextLine();
				if (buscar(cargamentos, nombre) == -1) {
					System.out.println("Ya existe");
				} else {
					System.out.println("Procedencia: ");
					procedencia = sc.nextLine();
					System.out.println("Kilos: ");
					kilos = sc.nextInt();
					System.out.println("Precio Coste");
					precioCoste = sc.nextDouble();
					System.out.println("Precio Venta");
					precioVenta = sc.nextDouble();
					car = new Cargamento(nombre, procedencia, kilos, precioCoste, precioVenta);
					cargamentos.add(car);
				}
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				break;
			case 6:
				break;
			case 7:
				break;
			default:
			}
		} while (opt != 6);
		System.out.println(" === FIN DEL PROGRAMA === ");
	}

	public static int buscar(ArrayList<Cargamento> cargamentos, String nombre) {
		for (int i = 0; i < cargamentos.size(); i++) {
			if (cargamentos.get(i).getNombreFruta().equalsIgnoreCase(nombre))
				return i;
		}
		return -1;
	}
}
