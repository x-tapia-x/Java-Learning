package ejemplosIA;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.*;

public class EjemIA_01_WRITE {

	public static void main(String[] args) {

		String linea;
		Scanner sc = new Scanner(System.in);
		Path file = Paths.get("salida.txt");
		Charset charset = Charset.forName("UTF-8");

		try (BufferedWriter writer = Files.newBufferedWriter(file, charset, CREATE, WRITE, TRUNCATE_EXISTING)) {
			do {
				System.out.println("Escribe línea (FIN para salir):");
				linea = sc.nextLine();

				if (!linea.equalsIgnoreCase("FIN")) {
					writer.write(linea);
					writer.newLine();
				}

			} while (!linea.equalsIgnoreCase("FIN"));

		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}