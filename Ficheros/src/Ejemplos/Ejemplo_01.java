package Ejemplos;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Ejemplo_01 {

	public static void main(String[] args) {
		Path p = Paths.get("..");
		System.out.println(p.toAbsolutePath());
		if (Files.isDirectory(Paths.get(".."))) {
			try {
				DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(".."));
				// Abre el directorio y le da acceso a todo lo que contiene, permite recorrer
				// los archivos como si fuese una lista
				for (Path path : stream) {
					System.out.println(path.getFileName());
				}
			} catch (IOException e) {
				System.err.println(e);
			}
		}
	}
}
