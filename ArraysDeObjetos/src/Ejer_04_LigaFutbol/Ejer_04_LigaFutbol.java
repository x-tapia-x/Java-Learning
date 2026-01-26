package Ejer_04_LigaFutbol;

import java.util.Scanner;

public class Ejer_04_LigaFutbol {
	static Scanner sc = new Scanner(System.in);
	static Equipo[] equipos = new Equipo[10];

	public static void main(String[] args) {

		String nameEquipo;
		for (int i = 0; i < equipos.length; i++) {
			System.out.println("Equipo Nº" + (i + 1) + ": ");
			nameEquipo = sc.nextLine();
			equipos[i] = new Equipo(nameEquipo);
		}

	}

	public static void menu() {
		int opt;
		do {
			opt = 0;
			System.out.println("1. Anotar Partido");
			System.out.println("2. Ordenar los equipos por puntos");
			System.out.println("3. Mostrar la info de los equipos");
			System.out.println("4. Salir");
			do {
				System.out.print("Opción: ");
				opt = sc.nextInt();
				if (opt < 0 && opt > 4) {
					System.out.println("Opción no válida");
				}
			} while (opt < 0 && opt > 4);

			String nameEq1, nameEq2;
			int pos1, pos2;
			int golesEq1, golesEq2;

			switch (opt) {
			case 1:
				System.out.println("Equipo 1:");
				nameEq1 = sc.nextLine();
				System.out.println("Equipo 2:");
				nameEq2 = sc.nextLine();
				pos1 = buscarEquipo(nameEq1);
				pos2 = buscarEquipo(nameEq2);
				if (pos1 == -1 || pos2 == -1) {
					System.out.println("Goles de " + equipos[pos1] + ": ");
					golesEq1 = sc.nextInt();
					System.out.println("Goles de " + equipos[pos2] + ": ");
					golesEq2 = sc.nextInt();
					eq1.anotarPartido(eq2, goles1, goles2);
				}
				break;
			case 2:
				break;
			case 3:
				break;

			}

		} while (opt != 4);
	}

	public static int buscarEquipo(String nombreEq) {
		for (int i = 0; i < equipos.length; i++) {
			if (equipos[i].getNombre().equals(nombreEq)) {
				return i;
			}
		}
		return -1;
	}
}
