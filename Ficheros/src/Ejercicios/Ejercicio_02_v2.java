package Ejercicios;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_02_v2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		String ruta1;
		String ruta2;

		System.out.print("Ruta 1: ");
		ruta1 = sc.nextLine();

		System.out.print("Ruta 2: ");
		ruta2 = sc.nextLine();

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

			try {
				Files.copy(fichero1, fichero2);
				System.out.println("Copiado con éxito");
			} catch (FileAlreadyExistsException e) {
				System.out.println("El archivo ya existe");
				System.out.println("¿Quieses sobreescribirlo(True/False)?");
				confimar = sc.nextBoolean();
				try {
					Files.delete(fichero2);
					Files.copy(fichero1, fichero2);
				} catch (Exception e1) {
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
