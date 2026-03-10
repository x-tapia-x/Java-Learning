package trimestre_2.controlFicheros2;

import static java.nio.file.StandardOpenOption.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class controlFicheros2 {

	public static void main(String[] args) {
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		ArrayList<Libro> libros = new ArrayList<Libro>();

		Path directorio = Paths.get(".");
		Path fichVolcado = Paths.get("GeisonTapia.txt");

		if (Files.exists(fichVolcado)) {
			try {
				BufferedWriter writer = Files.newBufferedWriter(fichVolcado, charset, TRUNCATE_EXISTING);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		DirectoryStream<Path> stream1;
		try {
			stream1 = Files.newDirectoryStream(directorio);
			for (Path path : stream1) {
				String nombre = path.getFileName().toString();
				if (nombre.startsWith("ventas")) {
					crearLibros(path);
				}
			}
		} catch (IOException x) {
			System.out.println("Error de permisos");
		}
	}

	public static void crearLibros(Path file) throws IOException {
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		reader = Files.newBufferedReader(file, charset);

		Path fileEscribir = Paths.get("GeisonTapia.txt");

		BufferedWriter writer = Files.newBufferedWriter(fileEscribir, charset, CREATE, WRITE, APPEND);

		String line = null, linea;
		String[] datos;
		while ((line = reader.readLine()) != null) {
			datos = line.split(",");
			if (datos.length == 3) {
				try {
					if (Double.parseDouble(datos[2].trim()) > 20) {
						linea = "Titulo: '" + datos[0].trim() + "' autor: " + datos[1].trim();
						System.out.println(linea);
						writer.write(linea);
						writer.newLine();
					}
				} catch (NumberFormatException e) {
					System.out.println("Error, Precio no double");
				}
			}
		}
		writer.close();
		reader.close();

	}
}
