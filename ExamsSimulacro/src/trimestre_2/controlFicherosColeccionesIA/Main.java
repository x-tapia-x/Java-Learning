package trimestre_2.controlFicherosColeccionesIA;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import trimestre_2.controlFicheros.Propietario;

public class Main {

	public static void main(String[] args) throws IOException {
		Path file = Paths.get("libros.txt");
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		BufferedWriter writer = null;
		int ISBN, añoPublicacion;
		String titulo, autor;

		if (!Files.exists(file)) {
			System.out.println("No existe");
		} else {
			try {
				String line = null;
				String datos[];

				ArrayList<Libro> libros = new ArrayList<Libro>();
				reader = Files.newBufferedReader(file, charset);
				while ((line = reader.readLine()) != null) {
					datos = line.split(";");
					ISBN = Integer.parseInt(datos[0]);
					// Examen IA Ficheros y Colecciones
					libros.add(new Libro(ISBN, datos[1], datos[2], Integer.parseInt(datos[3])));
					System.out.println(datos[0] + " - " + datos[1] + " - " + datos[2] + " - " + datos[3]);
					System.out.println(libros.getLast());
				}
			} catch (IOException x) {
				System.err.format("IOException: %s%n", x);
			} finally {
				if (reader != null) {
					reader.close();
				}
				if (writer != null) {
					writer.close();
				}
			}
		}
	}

}
