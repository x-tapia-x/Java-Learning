package ejemplosIA;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;

import static java.nio.file.StandardOpenOption.*;

public class EjemIA_04_DELETE_ON_CLOSE {

	public static void main(String[] args) {

		Path file = Paths.get("temporal.txt");
		Charset charset = Charset.forName("UTF-8");

		try (BufferedWriter writer = Files.newBufferedWriter(file, charset, CREATE, WRITE, DELETE_ON_CLOSE)) {

			writer.write("Este archivo se borrará al cerrar.");
			writer.newLine();

			System.out.println("Archivo creado. Se eliminará al terminar el programa.");

		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}