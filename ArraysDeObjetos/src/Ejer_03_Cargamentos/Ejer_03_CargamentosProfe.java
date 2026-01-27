package Ejer_03_Cargamentos;

import java.util.Scanner;

public class Ejer_03_CargamentosProfe {

	static Scanner sc = new Scanner(System.in);

	static Cargamento cargamentos[];
	static int cargAltas = 0;

	public static void main(String[] args) {
		int cantCarg;

		do {
			System.out.print("Cargamentos: ");
			cantCarg = sc.nextInt();
			if (cantCarg < 1 || cantCarg > 10) {
				System.out.println("Num de cargamentos max 10 y min 1");
			}
		} while (cantCarg < 1 || cantCarg > 10);

		cargamentos = new Cargamento[cantCarg];

		cargamentos[0] = new Cargamento("Manzana", "España", 0, 10.5, 14.75);
		cargamentos[1] = new Cargamento("Kiwi", "Francia", 10, 11, 15);
		cargamentos[2] = new Cargamento("Uva", "Colombia", 0, 12, 16);
		cargamentos[3] = new Cargamento("Babana", "Alemania", 0, 13, 17);
		cargamentos[4] = new Cargamento("Mandarina", "China", 20, 14, 18);
		cargAltas = 5;

		int opcion = 0;
		do {
			menu();
			do {
				System.out.print("Opción: ");
				opcion = sc.nextInt();
			} while (opcion < 1 || opcion > 7);

			String nombreFruta, procedencia;
			int kilos, pos;
			double precioCosteKilo, precioVentaKilo;
			double rebaja;
			boolean noEncontrado = true;
			sc.nextLine();
			switch (opcion) {
			case 1:
				if (cargAltas <= cargamentos.length) {
					System.out.print("Nombre fruta: ");
					nombreFruta = sc.nextLine();
					System.out.print("Procedencia: ");
					procedencia = sc.nextLine();
					System.out.print("Kilos: ");
					kilos = sc.nextInt();
					System.out.print("Precio Coste: ");
					precioCosteKilo = sc.nextDouble();
					System.out.print("Precio Venta: ");
					precioVentaKilo = sc.nextDouble();

					cargamentos[cargAltas] = new Cargamento(nombreFruta, procedencia, kilos, precioCosteKilo,
							precioVentaKilo);
					cargAltas++;

				} else {
					System.out.println("Cantidad de cargamentos superada");
				}
				break;
			case 2:
				for (int i = 0; i < cargAltas; i++) {
					System.out.println(cargamentos[i].toString());
					System.out.println("--------");
				}
				break;
			case 3:
				System.out.print("Nombre fruta: ");
				nombreFruta = sc.nextLine();
				System.out.print("Procedencia: ");
				procedencia = sc.nextLine();
				// hay que tenerlo en cuenta en la busqueda??

				pos = buscarCargamento(nombreFruta, procedencia);
				if (pos >= 0) {
					System.out.print("Rebaja: ");
					rebaja = sc.nextDouble();
					if (cargamentos[pos].rebajar(rebaja))
						System.out.println("Rebajado con exito");
					else
						System.out.println("No se puede hacer la rebaja");
				} else {
					System.out.println("Cargamento no encontrado");
				}

				break;
			case 4:

				System.out.print("Nombre fruta: ");
				nombreFruta = sc.nextLine();
				System.out.print("Kilos: ");
				kilos = sc.nextInt();
				pos = 0;
				do {
					pos = buscarCargamento2(nombreFruta, pos);
					if (pos >= 0) {
						if (kilos >= cargamentos[pos].getKilos())
							cargamentos[pos].vender(kilos);
						else {
							noEncontrado = false;
						}
					} else {
						System.out.println("Cargamento no encontrado");
					}
				} while (noEncontrado);

				break;
			case 5:
				System.out.println("Beneficio Almacen: " + Cargamento.getBeneficio());
				break;
			case 6:
				int i;
				for (i = 0; i < cargAltas; i++) {
					if (cargamentos[i].getKilos() == 0) {
						for (int j = i; j < cargAltas - 1; j++) {
							cargamentos[j] = cargamentos[j + 1];
						}
						i--; // para inspeccionar la celda que acabo de rellenar
						cargAltas--;
						cargamentos[cargAltas] = null; // no es impresindibleº
					}
				}
				if (i == cargAltas) {
					System.out.println("No hay cargamentos vacíos");
				}
				break;
			case 7:
				System.out.println("Fin del programa");
				break;
			}
		} while (opcion != 7);
	}

	public static void menu() {
		System.out.println(" ======== Elige una opción ======== ");
		System.out.println(" 1. Dar de alta un cargamento");
		System.out.println(" 2. Mostrar toda la info de todos los cargamentos");
		System.out.println(" 3. Rebajar un cargamento");
		System.out.println(" 4. Vender");
		System.out.println(" 5. Beneficio obtenido");
		System.out.println(" 6. Borrar los cargamentos con 0kg");
		System.out.println(" 7. Salir");
	}

	public static int buscarCargamento(String nombreF, String procedencia) {
		for (int i = 0; i < cargAltas; i++) {
			if (nombreF.equalsIgnoreCase(cargamentos[i].getNombreFruta())
					&& procedencia.equalsIgnoreCase(cargamentos[i].getProcedencia())) {

			}
		}
		return -1;
	}

	public static int buscarCargamento2(String nombreF, int post) {
		for (int i = post; i < cargAltas; i++) {
			if (cargamentos[i].getNombreFruta().equals(nombreF)) {
				return i;
			}
		}
		return -1;
	}

	public static void borrarTodosLosCargamentosSinKilos() {
		for (int i = 0; i < cargAltas; i++) {
			// System.out.println(cargamentos[i].getKilos());
			if (cargamentos[i].getKilos() == 0) {
				cargamentos[i] = null;
				for (int j = i; j < cargAltas; j++) {
					cargamentos[j] = cargamentos[j + 1];
					cargamentos[j + 1] = null;
				}
				cargAltas--;
				i--;
			}
		}
	}

}
