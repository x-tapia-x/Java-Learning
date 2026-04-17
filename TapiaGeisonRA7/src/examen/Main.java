package examen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		System.out.println(" = = =  = = = EMPRESA DE VENTAS = = =  = = = ");
		System.out.print("Cuantos comerciales? ");
		int cantComerciales = sc.nextInt();
		ArrayList<Comercial> comerciales = new ArrayList<Comercial>();
		if (cantComerciales < 1 || cantComerciales > 4) {
			System.out.println("Comerciales deben ser entre 1 y 4");
			System.exit(0);
		}

		String nombreComercial, tipoComercial, marca;
		double importeFijo;
		int unidades;
		System.out.print("Cuanto es el sueldo fijo?: ");
		importeFijo = sc.nextDouble();
		SueldoFijo.establecerImporteFijo(importeFijo);
		sc.nextLine();

		// comerciales.add(new SueldoFijo("Geison"));
		// comerciales.add(new Comisión("Fabricio"));
		// comerciales.add(new Comisión("Frank"));
		// comerciales.add(new SueldoFijo("Carlos"));

		for (int i = comerciales.size(); i < cantComerciales; i++) {
			System.out.print("Nombre comercial: ");
			nombreComercial = sc.nextLine();
			System.out.print("Qué tipo es? (Fijo/Comisión): ");
			tipoComercial = sc.nextLine();
			if (tipoComercial.equalsIgnoreCase("Fijo")) {
				comerciales.add(new SueldoFijo(nombreComercial));
			} else {
				if (tipoComercial.equalsIgnoreCase("Comisión")) {
					comerciales.add(new Comisión(nombreComercial));
				} else {
					System.out.println("Tipo no permitido");
					i--;
				}
			}
		}

		for (Comercial comercial : comerciales) {
			System.out.println(comercial);
		}

		int numComercial;
		int pos = -1;
		do {
			System.out.print("Número de comercial: ");
			numComercial = sc.nextInt();
			if (numComercial > cantComerciales) {
				System.out.println("NO puede ser mayor que la cantidad de comerciales");
			} else {
				if (numComercial != -1) {
					pos = buscarComercial(comerciales, numComercial);
					if (pos == -1) {
						System.out.println("Comercial no encontrado");
					} else {
						marca = generarMarca();
						System.out.println("Marca: " + marca);
						System.out.print("Unidades a vender: ");
						unidades = sc.nextInt();
						comerciales.get(pos).vender(unidades, marca);
					}
				}
			}
		} while (numComercial != -1);

		for (Comercial comercial : comerciales) {
			comercial.pagar();
		}

		marca = generarMarca();
		pos = mayorMarca(comerciales, marca);
		System.out.println("Comercial que más vendió de la marca " + marca + ": ");
		System.out.println(comerciales.get(pos));
		System.out.println("Tipo de empelado: " + comerciales.get(pos).getClass().getSimpleName());

		Collections.sort(comerciales, new GanadoTipo());
		for (Comercial comercial : comerciales) {
			System.out.println(comercial);
		}
	}

	public static String generarMarca() {
		Random r = new Random();
		int num = r.nextInt(3) + 1;
		String marca = "";
		switch (num) {
		case 1:
			marca = "A";
			break;
		case 2:
			marca = "B";
			break;
		case 3:
			marca = "C";
			break;
		}
		return marca;
	};

	public static int buscarComercial(ArrayList<Comercial> comerciales, int numero) {
		for (int i = 0; i < comerciales.size(); i++) {
			if (comerciales.get(i).getNumEmpleado() == numero) {
				return i;
			}
		}
		return -1;
	}

	public static int mayorMarca(ArrayList<Comercial> comerciales, String marca) {
		int mayorCantidad = 0;
		int pos = -1;
		for (int i = 0; i < comerciales.size(); i++) {
			if (comerciales.get(i).cantidadVendidaMarca(marca) > mayorCantidad) {
				mayorCantidad = comerciales.get(i).cantidadVendidaMarca(marca);
				pos = i;
			}
		}
		return pos;
	}
}
