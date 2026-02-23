package Ejercicios;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_02 {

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
		
		if (!Files.exists(fichero1)) {
			System.out.println("No existe el fichero");
			System.exit(0);
		} else {
			try {
				Files.copy(fichero1, fichero2);
				System.out.println("Archivo copiado con éxito");
			} catch (FileAlreadyExistsException e) {
				System.out.println("El archivo ya existe");
				// si hay un directorio ya con ese mismo nombre dice que ya existe
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
