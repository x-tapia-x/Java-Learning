package Ejercicios;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_02_v2 {
	static String rutaActual = System.getProperty("user.dir") + "/DirectorioPadre/";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		String ruta1;
		String ruta2;

		System.out.print("Ruta 1: ");
		ruta1 = rutaActual + sc.nextLine();

		System.out.print("Ruta 2: ");
		ruta2 = rutaActual + sc.nextLine();

		Path fichero1 = Paths.get(ruta1);
		Path fichero2 = Paths.get(ruta2);
		boolean confimar;

		if (!Files.exists(fichero1)) {
			System.out.println("No existe el fichero");
			System.exit(0);
		} else {
			try {
				if (Files.exists(fichero2)) {
					System.out.println("¿Quieses sobreescribirlo(True/False)?");
					confimar = sc.nextBoolean();
					if (confimar) {
						Files.delete(fichero2);
						Files.copy(fichero1, fichero2);
						System.out.println("Archivo sobreescrito");
					} else {
						System.out.println("No copiamos nada");
					}
				} else {
					Files.copy(fichero1, fichero2);
					System.out.println("Copiado con éxito");
				}
			} catch (IOException e) {
				System.out.println("Error de permisos");
			}
		}

	}

}
