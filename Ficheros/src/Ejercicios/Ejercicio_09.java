package Ejercicios;

import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_09 {

	static String rutaPrueba = "DirectorioPadre";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Directorio: ");
		String dir = sc.nextLine();

		Path directorio = Paths.get(rutaPrueba, dir);

		if (!Files.exists(directorio)) {
			System.out.println("No existe");
		} else {
			if (!Files.isDirectory(directorio)) {
				System.out.println("No es un directorio");
			} else {
				try (DirectoryStream<Path> stream = Files.newDirectoryStream(directorio)) {
					Charset charset = Charset.forName("UTF-8");
					BufferedReader reader = null;
					for (Path path : stream) {
						System.out.println(" ---> " + path.getFileName());
						if (!Files.isDirectory(path)) {
							reader = Files.newBufferedReader(path, charset);
							String line = null;
							while ((line = reader.readLine()) != null) {
								System.out.println(line);
							}
						}
					}
				} catch (Exception e) {
					System.out.println("Error");
				}
			}
		}
	}

}
