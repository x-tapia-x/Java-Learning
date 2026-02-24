package Ejercicios;

import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		System.out.print("Directorio: ");
		String dir = sc.nextLine();

		Path directorio = Paths.get(dir);
		boolean confirmacion;

		if (!Files.exists(directorio)) {
			System.out.println("NO existe");
		} else {
			if (!Files.isDirectory(directorio)) {
				System.out.println("No es un directorio");
			} else {
				try {
					Files.delete(directorio);
				} catch (DirectoryNotEmptyException e) {
					System.out.println("No está vacio");
					System.out.println("Quieres eliminarla(true/false)? ");
					confirmacion = sc.nextBoolean();
					if (confirmacion) {
						eliminarFicheros(directorio);
						System.out.println("Se han eliminado los ficheros del directorio");
						try {
							Files.delete(directorio);
							System.out.println("Se ha eliminado el directorio");
						} catch (IOException e1) {
							System.out.println("Error");
						}
					} else {
						System.out.println("NO se ha elimnado el directorio");
					}
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		}
	}

	public static void eliminarFicheros(Path directorio) {
		DirectoryStream<Path> stream;
		try {
			stream = Files.newDirectoryStream(directorio);
			for (Path path : stream) {
				Files.delete(path);
			}
		} catch (IOException e) {
			System.out.println("Error en permisos");
		}
	}

}
