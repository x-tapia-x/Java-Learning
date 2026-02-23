package Ejercicios;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		System.out.print("Directorio: ");
		String ruta1 = sc.nextLine();
		System.out.print("Letra: ");
		String letra = sc.nextLine().toLowerCase();

		String nombre;
		Path directorio1 = Paths.get(ruta1);

		if (!Files.exists(directorio1)) {
			System.out.println("No existe el fichero");
			System.exit(0);
		} else {
			if (!Files.isDirectory(directorio1)) {
				System.out.println("No es un directorio");
			} else {
				try {
					DirectoryStream<Path> stream = Files.newDirectoryStream(directorio1);
					for (Path path : stream) {
						if (!Files.isDirectory(path)) {
							nombre = path.getFileName().toString().toLowerCase();
							if (nombre.startsWith(letra)) {
								Files.delete(path);
								System.out.println("Archivo eliminado: " + path.getFileName());
							} else
								System.out.println("Archivo NO eliminado: " + path.getFileName());
						} else {
							System.out.println("Es un directorio: " + path.getFileName());
						}
					}
				} catch (IOException e) {
					System.out.println("Error en permisos");
				}
			}
		}

	}

}
