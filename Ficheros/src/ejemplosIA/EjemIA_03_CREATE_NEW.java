package ejemplosIA;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.*;

public class EjemIA_03_CREATE_NEW {

	public static void main(String[] args) {

		String linea;
		Scanner sc = new Scanner(System.in);
		// Path file = Paths.get("nuevo.txt");
		Path file = Paths.get("salida.txt");
		Charset charset = Charset.forName("UTF-8");

		try (BufferedWriter writer = Files.newBufferedWriter(file, charset, CREATE_NEW, WRITE)) {

			do {
				System.out.println("Escribe línea (FIN para salir):");
				linea = sc.nextLine();

				if (!linea.equalsIgnoreCase("FIN")) {
					writer.write(linea);
					writer.newLine();
				}

			} while (!linea.equalsIgnoreCase("FIN"));

		} catch (FileAlreadyExistsException e) {
			System.out.println("El archivo ya existe.");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

}
