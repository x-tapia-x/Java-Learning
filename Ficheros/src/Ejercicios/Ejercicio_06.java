package Ejercicios;

import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_06 {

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
					System.out.print("Quieres eliminarlo(true/false)?: ");
					confirmacion = sc.nextBoolean();
					if (confirmacion) {
						eliminarDirectorioForzado(directorio);
					} else {
						System.out.println("NO se ha elimnado el directorio " + directorio.getFileName());
					}
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		}
	}

	public static void eliminarDirectorioForzado(Path directorio) {
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(directorio)) {
			for (Path path : stream) {
				try {
					Files.delete(path);
					System.out.println("Eliminado archivo: " + directorio.getFileName() + "/" + path.getFileName());
				} catch (DirectoryNotEmptyException e) {
					eliminarDirectorioForzado(path);
					System.out.println("Eliminado Directorio: " + directorio.getFileName() + "/" + path.getFileName());
				}
			}
			Files.delete(directorio);
			System.out.println("Directorio eliminado: " + directorio.getFileName());
		} catch (IOException e1) {
			System.out.println("Error aquí");
		}
	}
}
