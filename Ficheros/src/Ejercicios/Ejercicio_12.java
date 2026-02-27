package Ejercicios;

import static java.nio.file.StandardOpenOption.APPEND;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_12 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);

		System.out.print("Fichero: ");
		String fich = sc.nextLine();

		Path file = Paths.get(fich);
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		if (!Files.exists(file)) {
			System.out.println("Fichero No existe");
		} else {
			System.out.print("Fichero Destino: ");
			fich = sc.nextLine();
			Path file2 = Paths.get(fich);

			if (!Files.exists(file2)) {
				System.out.println("Fichero destino No existe");
			} else {
				String palabra;
				System.out.print("Palabra: ");
				palabra = sc.nextLine();
				try {
					reader = Files.newBufferedReader(file, charset);
					BufferedWriter writer = Files.newBufferedWriter(file2, charset, APPEND);
					String line = null;
					while ((line = reader.readLine()) != null) {
						if (buscarPalabra(line, palabra)) {
							writer.write(line);
							writer.newLine();
						}
					}
				} catch (IOException x) {
					System.err.format("IOException: %s%n", x);
				} finally {
					reader.close();
				}
			}
		}
	}

	public static boolean buscarPalabra(String line, String palabra) {
		line = line.toLowerCase();
		palabra = palabra.toLowerCase();
		if (line.indexOf(palabra) == -1) {
			return false;
		}
		return true;
	}
}
