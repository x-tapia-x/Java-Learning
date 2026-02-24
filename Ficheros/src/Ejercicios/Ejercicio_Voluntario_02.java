package Ejercicios;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_Voluntario_02 {
	static String rutaActual = System.getProperty("user.dir") + "/DirectorioPadre/";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String dir, nombre;
		Path directorio;

		System.out.print("Directorio: ");
		dir = rutaActual + sc.nextLine();

		directorio = Paths.get(dir);
		Path nuevoPath;

		try {
			DirectoryStream<Path> stream1 = Files.newDirectoryStream(directorio);
			for (Path path : stream1) {
				nombre = path.getFileName().toString();
				nombre = nombre.substring(0, 1).toUpperCase() + nombre.substring(1, nombre.length());
				nuevoPath = Paths.get(dir + "/" + nombre);
				Files.move(path, nuevoPath);
			}
			System.out.println("Se han cambiado el nombre a todos los archivos");
		} catch (IOException e) {
			System.out.println("Error, sin permisos");
		}

	}

}
