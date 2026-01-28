package Ejer_04_LigaFutbol;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejer_04_LigaFutbol_Ficheros {
	static Scanner sc = new Scanner(System.in);
	static Equipo[] equipos = new Equipo[10];

	public static void main(String[] args) {

		String nombre = "/home/inf1/DAW2027/Programación/Java-Learning/ArraysDeObjetos/src/Ejer_04_LigaFutbol/equipos";
		Path entrada = Paths.get(nombre);
		Charset charset = Charset.forName("UTF-8");

		String[] equiposFich = new String[10];

		try (BufferedReader reader = Files.newBufferedReader(entrada, charset)) {

			String line;
			int i = 0;

			while ((line = reader.readLine()) != null && i < equiposFich.length) {
				equiposFich[i] = line;
				i++;
			}

		} catch (IOException e) {
			System.out.println("Error al leer el fichero");
		}

		// String nameEquipo;
		for (int i = 0; i < equipos.length && equiposFich[i] != null; i++) {
			System.out.println("Equipo Nº" + (i + 1) + ": " + equiposFich[i]);
			equipos[i] = new Equipo(equiposFich[i]);

			// System.out.println("Equipo Nº" + (i + 1) + ": ";
			// nameEquipo = nextLine();
			// equipos[i] = new Equipo(nameEquipo);
		}
		System.out.println();
		menu();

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
				if (opt < 0 || opt > 4) {
					System.out.println("Opción no válida");
				}
			} while (opt < 0 || opt > 4);

			String nameEq1, nameEq2;
			int pos1, pos2;
			int golesEq1, golesEq2;

			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("Equipo 1: ");
				nameEq1 = sc.nextLine();
				System.out.print("Equipo 2: ");
				nameEq2 = sc.nextLine();
				pos1 = buscarEquipo(nameEq1);
				pos2 = buscarEquipo(nameEq2);
				if (pos1 != -1 && pos2 != -1) {
					System.out.print("Goles de " + equipos[pos1].getNombre() + ": ");
					golesEq1 = sc.nextInt();
					System.out.print("Goles de " + equipos[pos2].getNombre() + ": ");
					golesEq2 = sc.nextInt();
					equipos[pos1].anotarPartido(equipos[pos2], golesEq1, golesEq2);
				} else {
					if (pos1 == -1) {
						System.out.println("Equipo " + nameEq1 + " no encontrado");
					}
					if (pos2 == -1) {
						System.out.println("Equipo " + nameEq2 + " no encontrado");
					}
				}
				break;
			case 2:
				ordenarEquiposPorPuntos();
				break;
			case 3:
				for (int i = 0; i < equipos.length; i++) {
					System.out.println(equipos[i].toString());
				}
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

	public static void ordenarEquiposPorPuntos() {
		int j, k;
		Equipo aux;
		int tam = equipos.length;
		for (j = 1; j < tam; j++) {
			for (k = 0; k < tam - j; k++) {
				// En cada vuelta llevo el elemento mayor al final del array.
				if (equipos[k].getPuntos() < equipos[k + 1].getPuntos()) {
					// Si un elemento es mayor que el siguiente, los intercambio
					aux = equipos[k];
					equipos[k] = equipos[k + 1];
					equipos[k + 1] = aux;
				}
			}
		}
	}

}
